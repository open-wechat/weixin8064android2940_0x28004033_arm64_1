package com.tencent.thumbplayer.datatransport.resourceloader;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.tencent.thumbplayer.api.resourceloader.ITPAssetResourceLoaderListener;
import com.tencent.thumbplayer.api.resourceloader.TPAssetResourceLoadingContentInformationRequest;
import com.tencent.thumbplayer.core.downloadproxy.utils.TPDLFileSystem;
import com.tencent.thumbplayer.core.downloadproxy.utils.TPDLIOUtil;
import com.tencent.thumbplayer.utils.TPLogUtil;
import com.tencent.thumbplayer.utils.TPThreadPool;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;

/* loaded from: classes14.dex */
public class TPAssetResourceLoader implements ITPAssetResourceLoader {
    private static final int MSG_ON_START_READ_DATA = 256;
    private static final int MSG_ON_STOP_READ_DATA = 257;
    private static String TAG = "TPAssetResourceLoader";
    private static final String mCacheDir = "resourceLoader";
    private EventHandler mCallbackForResourceLoaderHandler;
    private TPAssetResourceLoadingContentInformationRequest mContentInformation;
    private Context mContext;
    private HandlerThread mHandlerThread;
    private ITPAssetResourceLoaderListener mTPAssetResourceLoaderListener;
    private HandlerThread mWriteDataThread;
    private long mDataTotalSize = 0;
    private String mContentType = "";
    private String mBusinessFilePath = "";
    private String mDataCacheFilePath = "";
    private String mFileSuffix = ".mp4";
    private int mRequestNum = 0;
    private ArrayList<TPAssetResourceLoadingRequest> mLoadingRequests = new ArrayList<>();

    public class EventHandler extends Handler {
        public EventHandler(Looper looper) {
            super(looper);
        }

        private boolean handleIsRequestToEnd(long j16, long j17) {
            boolean z16 = TPAssetResourceLoader.this.mDataTotalSize > 0 && j17 + j16 >= TPAssetResourceLoader.this.mDataTotalSize;
            if (z16) {
                TPAssetResourceLoader.this.clearRequestList();
            }
            return z16;
        }

        private void handleRequestToLoad(long j16, long j17, String str, String str2, int i16, int i17) {
            TPAssetResourceLoadingRequest tPAssetResourceLoadingRequest = new TPAssetResourceLoadingRequest(j16, j17, i17, handleIsRequestToEnd(j16, j17));
            tPAssetResourceLoadingRequest.setDataWriteThreadLooper(TPAssetResourceLoader.this.mWriteDataThread.getLooper());
            tPAssetResourceLoadingRequest.setDataWritePath(TPAssetResourceLoader.this.getDataFilePath(i16, str, str2));
            tPAssetResourceLoadingRequest.setContentInformation(TPAssetResourceLoader.this.mContentInformation);
            if (TPAssetResourceLoader.this.mTPAssetResourceLoaderListener.shouldWaitForLoadingOfRequestedResource(tPAssetResourceLoadingRequest)) {
                TPAssetResourceLoader.this.addRequest(tPAssetResourceLoadingRequest);
                TPLogUtil.i(TPAssetResourceLoader.TAG, "add to mLoadingRequests, requestId: " + i17);
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            TPLogUtil.d(TPAssetResourceLoader.TAG, "mCallbackForResourceLoaderHandler msg : " + message.what);
            if (TPAssetResourceLoader.this.mTPAssetResourceLoaderListener == null) {
                return;
            }
            int i16 = message.what;
            if (i16 != 256) {
                if (i16 != 257) {
                    return;
                }
                TPLogUtil.i(TPAssetResourceLoader.TAG, "stop read data");
                TPAssetResourceLoader.this.handleStopReadData(message.arg1);
                return;
            }
            TPLogUtil.i(TPAssetResourceLoader.TAG, "start read data");
            StartReadDataParams startReadDataParams = (StartReadDataParams) message.obj;
            long j16 = startReadDataParams.requestStart;
            long j17 = startReadDataParams.requestEnd;
            String str = startReadDataParams.fileKey;
            String str2 = startReadDataParams.fileName;
            int i17 = message.arg1;
            int i18 = message.arg2;
            TPLogUtil.i(TPAssetResourceLoader.TAG, "start read data, requestStart: " + j16 + " requestEnd:" + j17 + " requestId:" + i18);
            long requestLength = TPAssetResourceLoader.this.getRequestLength(j16, j17);
            if (requestLength <= 0) {
                TPLogUtil.e(TPAssetResourceLoader.TAG, "requestLength invalid, check requestStart and requestEnd");
            } else {
                handleRequestToLoad(j16, requestLength, str2, str, i17, i18);
            }
        }
    }

    public static class StartReadDataParams {
        String fileKey;
        String fileName;
        long requestEnd;
        long requestStart;

        private StartReadDataParams() {
        }
    }

    public TPAssetResourceLoader(Context context, Looper looper) {
        this.mContext = context;
        if (looper == null) {
            HandlerThread handlerThreadObtainShareThread = TPThreadPool.getInstance().obtainShareThread();
            this.mHandlerThread = handlerThreadObtainShareThread;
            looper = handlerThreadObtainShareThread.getLooper();
        }
        this.mCallbackForResourceLoaderHandler = new EventHandler(looper);
        this.mWriteDataThread = TPThreadPool.getInstance().obtainHandleThread("TPAssetResourceLoader-dataWriteThread");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void addRequest(TPAssetResourceLoadingRequest tPAssetResourceLoadingRequest) {
        ArrayList<TPAssetResourceLoadingRequest> arrayList = this.mLoadingRequests;
        if (arrayList != null) {
            arrayList.add(tPAssetResourceLoadingRequest);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void clearRequestList() {
        ArrayList<TPAssetResourceLoadingRequest> arrayList = this.mLoadingRequests;
        if (arrayList != null) {
            Iterator<TPAssetResourceLoadingRequest> it = arrayList.iterator();
            while (it.hasNext()) {
                TPAssetResourceLoadingRequest next = it.next();
                next.cancelRequest();
                this.mTPAssetResourceLoaderListener.didCancelLoadingRequest(next);
            }
            this.mLoadingRequests.clear();
        }
    }

    private String getBusinessFilePath() {
        return this.mBusinessFilePath;
    }

    private String getDataCacheFilePath(Context context, int i16) {
        if (TextUtils.isEmpty(this.mDataCacheFilePath)) {
            File externalCacheFile = TPDLFileSystem.getExternalCacheFile(context, mCacheDir, new SimpleDateFormat("yyyy-MM-dd").format(new Date()) + "-" + i16 + this.mFileSuffix);
            TPDLIOUtil.createFile(externalCacheFile);
            this.mDataCacheFilePath = externalCacheFile.getAbsolutePath();
        }
        return this.mDataCacheFilePath;
    }

    private synchronized int getDataReadyLength(long j16) {
        if (this.mLoadingRequests == null) {
            return 0;
        }
        int iMax = 0;
        for (int i16 = 0; i16 < this.mLoadingRequests.size(); i16++) {
            iMax = Math.max(iMax, this.mLoadingRequests.get(i16).getDataReadyLength(j16));
        }
        return iMax;
    }

    private synchronized TPAssetResourceLoadingRequest getLoadingRequestWithNum(int i16) {
        if (this.mLoadingRequests == null) {
            return null;
        }
        for (int i17 = 0; i17 < this.mLoadingRequests.size(); i17++) {
            TPAssetResourceLoadingRequest tPAssetResourceLoadingRequest = this.mLoadingRequests.get(i17);
            if (tPAssetResourceLoadingRequest.getLoadingDataRequest().getRequestNum() == i16) {
                return tPAssetResourceLoadingRequest;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getRequestLength(long j16, long j17) {
        if (j17 > 0) {
            return j17 - j16;
        }
        long j18 = this.mDataTotalSize;
        if (j18 <= 0) {
            return 536870912L;
        }
        return j18 - j16;
    }

    private void handleResourceLoaderCallback(int i16, int i17, int i18, Object obj) {
        EventHandler eventHandler = this.mCallbackForResourceLoaderHandler;
        if (eventHandler != null) {
            Message messageObtainMessage = eventHandler.obtainMessage();
            messageObtainMessage.what = i16;
            messageObtainMessage.arg1 = i17;
            messageObtainMessage.arg2 = i18;
            messageObtainMessage.obj = obj;
            this.mCallbackForResourceLoaderHandler.sendMessage(messageObtainMessage);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleStopReadData(int i16) {
        TPAssetResourceLoadingRequest loadingRequestWithNum = getLoadingRequestWithNum(i16);
        if (loadingRequestWithNum == null) {
            TPLogUtil.e(TAG, "TPAssetLoader can't find the request " + i16 + " with current loading requests");
            return;
        }
        loadingRequestWithNum.cancelRequest();
        TPLogUtil.i(TAG, "handleStopReadData, cancel the loading request with id " + i16);
        removeRequest(loadingRequestWithNum);
        this.mTPAssetResourceLoaderListener.didCancelLoadingRequest(loadingRequestWithNum);
    }

    private synchronized void removeRequest(TPAssetResourceLoadingRequest tPAssetResourceLoadingRequest) {
        ArrayList<TPAssetResourceLoadingRequest> arrayList = this.mLoadingRequests;
        if (arrayList != null) {
            arrayList.remove(tPAssetResourceLoadingRequest);
        }
    }

    @Override // com.tencent.thumbplayer.datatransport.resourceloader.ITPAssetResourceLoader
    public void fillInContentInformation() {
        if (this.mTPAssetResourceLoaderListener == null) {
            TPLogUtil.e(TAG, "listener not set");
            return;
        }
        TPAssetResourceLoadingContentInformationRequest tPAssetResourceLoadingContentInformationRequest = new TPAssetResourceLoadingContentInformationRequest();
        this.mContentInformation = tPAssetResourceLoadingContentInformationRequest;
        this.mTPAssetResourceLoaderListener.fillInContentInformation(tPAssetResourceLoadingContentInformationRequest);
        TPAssetResourceLoadingContentInformationRequest tPAssetResourceLoadingContentInformationRequest2 = this.mContentInformation;
        this.mContentType = tPAssetResourceLoadingContentInformationRequest2.contentType;
        this.mDataTotalSize = tPAssetResourceLoadingContentInformationRequest2.dataTotalSize;
        this.mBusinessFilePath = tPAssetResourceLoadingContentInformationRequest2.dataFilePath;
        TPLogUtil.i(TAG, "proxy start, mDataTotalSize: " + this.mDataTotalSize + " businessPath:" + this.mBusinessFilePath);
    }

    @Override // com.tencent.thumbplayer.datatransport.resourceloader.ITPAssetResourceLoader
    public String getContentType(int i16, String str, String str2) {
        return this.mContentType;
    }

    @Override // com.tencent.thumbplayer.datatransport.resourceloader.ITPAssetResourceLoader
    public String getDataFilePath(int i16, String str, String str2) {
        String businessFilePath = getBusinessFilePath();
        return !TextUtils.isEmpty(businessFilePath) ? businessFilePath : getDataCacheFilePath(this.mContext, i16);
    }

    @Override // com.tencent.thumbplayer.datatransport.resourceloader.ITPAssetResourceLoader
    public long getDataTotalSize(int i16, String str, String str2) {
        return this.mDataTotalSize;
    }

    @Override // com.tencent.thumbplayer.datatransport.resourceloader.ITPAssetResourceLoader
    public String getM3U8Content(int i16, String str, String str2) {
        return null;
    }

    @Override // com.tencent.thumbplayer.datatransport.resourceloader.ITPAssetResourceLoader
    public int onReadData(int i16, String str, String str2, long j16, long j17) {
        int iMin = (int) Math.min(getDataReadyLength(j16), j17);
        if (iMin <= 0) {
            return -1;
        }
        TPLogUtil.d(TAG, "onReadData, fileId: " + i16 + " readOffset: " + j16 + " readLength:" + j17 + " readyLength:" + iMin);
        return iMin;
    }

    @Override // com.tencent.thumbplayer.datatransport.resourceloader.ITPAssetResourceLoader
    public int onStartReadData(int i16, String str, String str2, long j16, long j17) {
        if (this.mTPAssetResourceLoaderListener == null) {
            TPLogUtil.e(TAG, "listener not set");
            return 0;
        }
        TPLogUtil.i(TAG, "onStartReadData, fileId:" + i16 + ", fileKey:" + str2 + ", requestStart:" + j16 + ", requestEnd:" + j17);
        int i17 = this.mRequestNum + 1;
        StartReadDataParams startReadDataParams = new StartReadDataParams();
        startReadDataParams.requestStart = j16;
        startReadDataParams.requestEnd = j17;
        startReadDataParams.fileKey = str2;
        startReadDataParams.fileName = str;
        handleResourceLoaderCallback(256, i16, i17, startReadDataParams);
        this.mRequestNum = i17;
        return i17;
    }

    @Override // com.tencent.thumbplayer.datatransport.resourceloader.ITPAssetResourceLoader
    public int onStopReadData(int i16, String str, String str2, int i17) {
        if (this.mTPAssetResourceLoaderListener == null) {
            TPLogUtil.e(TAG, "listener not set");
            return 0;
        }
        handleResourceLoaderCallback(257, i17, 0, null);
        return 0;
    }

    @Override // com.tencent.thumbplayer.datatransport.resourceloader.ITPAssetResourceLoader
    public void release() {
        TPLogUtil.i(TAG, "release start");
        reset();
        TPThreadPool.getInstance().recycle(this.mHandlerThread, this.mCallbackForResourceLoaderHandler);
        TPThreadPool.getInstance().recycle(this.mWriteDataThread, null);
        this.mHandlerThread = null;
        this.mWriteDataThread = null;
        this.mCallbackForResourceLoaderHandler = null;
        this.mLoadingRequests = null;
    }

    @Override // com.tencent.thumbplayer.datatransport.resourceloader.ITPAssetResourceLoader
    public void reset() {
        TPLogUtil.i(TAG, "reset start");
        clearRequestList();
        this.mDataTotalSize = 0L;
        this.mContentType = "";
        this.mBusinessFilePath = "";
        if (!TextUtils.isEmpty(this.mDataCacheFilePath)) {
            try {
                new File(this.mDataCacheFilePath).deleteOnExit();
                this.mDataCacheFilePath = "";
            } catch (Exception e16) {
                TPLogUtil.e(TAG, "reset, delete cache file has exception:" + e16.toString());
            }
        }
        EventHandler eventHandler = this.mCallbackForResourceLoaderHandler;
        if (eventHandler != null) {
            eventHandler.removeCallbacksAndMessages(null);
        }
    }

    @Override // com.tencent.thumbplayer.datatransport.resourceloader.ITPAssetResourceLoader
    public void setTPAssetResourceLoaderListener(ITPAssetResourceLoaderListener iTPAssetResourceLoaderListener) {
        this.mTPAssetResourceLoaderListener = iTPAssetResourceLoaderListener;
    }
}
