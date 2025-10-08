package com.tencent.thumbplayer.datatransport.resourceloader;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.tencent.thumbplayer.api.resourceloader.ITPAssetResourceLoadingDataRequest;
import com.tencent.thumbplayer.utils.TPLogUtil;
import com.tencent.thumbplayer.utils.TPReadWriteLock;
import java.io.RandomAccessFile;

/* loaded from: classes14.dex */
public class TPAssetResourceLoadingDataRequest implements ITPAssetResourceLoadingDataRequest {
    private static final boolean ENV_DEBUG = false;
    private static final int MAX_ASSET_READ_LEN = 1048576;
    private static final int MSG_RESPOND_WITH_DATA = 256;
    private static String TAG = "TPAssetResourceLoadingDataRequest";
    private long mCurrentOffset;
    private String mDataWritePath;
    private EventHandler mEventHandler;
    private TPReadWriteLock mLock = new TPReadWriteLock();
    private RandomAccessFile mRandomAccessFile;
    private long mReadyDataTotalSize;
    private long mRealOffset;
    private int mRequestNum;
    private long mRequestedLength;
    private long mRequestedOffset;
    private boolean mRequestsAllDataToEndOfResource;

    public static class DataWriteParams {
        byte[] data;
        long writeOffset;

        private DataWriteParams() {
        }
    }

    public class EventHandler extends Handler {
        public EventHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 256) {
                return;
            }
            DataWriteParams dataWriteParams = (DataWriteParams) message.obj;
            long j16 = dataWriteParams.writeOffset;
            byte[] bArr = dataWriteParams.data;
            int i16 = message.arg1;
            TPAssetResourceLoadingDataRequest tPAssetResourceLoadingDataRequest = TPAssetResourceLoadingDataRequest.this;
            if (!tPAssetResourceLoadingDataRequest.writeDataToPath(j16, bArr, tPAssetResourceLoadingDataRequest.mDataWritePath)) {
                TPLogUtil.e(TPAssetResourceLoadingDataRequest.TAG, "write data failed");
                return;
            }
            TPAssetResourceLoadingDataRequest.this.mLock.writeLock().lock();
            TPAssetResourceLoadingDataRequest.this.mRealOffset = i16 + j16;
            TPAssetResourceLoadingDataRequest.this.mLock.writeLock().unlock();
            TPLogUtil.i(TPAssetResourceLoadingDataRequest.TAG, "write data from " + j16 + " , with dataLength" + i16);
        }
    }

    public TPAssetResourceLoadingDataRequest(long j16, long j17, boolean z16) {
        this.mRequestedOffset = j16;
        this.mCurrentOffset = j16;
        this.mRealOffset = j16;
        this.mRequestedLength = j17;
        this.mRequestsAllDataToEndOfResource = z16;
    }

    private void internalMessage(int i16, int i17, int i18, Object obj) {
        EventHandler eventHandler = this.mEventHandler;
        if (eventHandler != null) {
            Message messageObtainMessage = eventHandler.obtainMessage();
            messageObtainMessage.what = i16;
            messageObtainMessage.arg1 = i17;
            messageObtainMessage.arg2 = i18;
            messageObtainMessage.obj = obj;
            this.mEventHandler.sendMessage(messageObtainMessage);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:31:0x003b A[EXC_TOP_SPLITTER, PHI: r4
  0x003b: PHI (r4v3 java.io.RandomAccessFile) = (r4v2 java.io.RandomAccessFile), (r4v7 java.io.RandomAccessFile) binds: [B:14:0x002d, B:18:0x0039] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean writeDataToPath(long r4, byte[] r6, java.lang.String r7) throws java.io.IOException {
        /*
            r3 = this;
            java.lang.String r0 = "fail to close mRandomAccessFile"
            java.io.RandomAccessFile r1 = new java.io.RandomAccessFile     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L24 java.io.FileNotFoundException -> L30
            java.lang.String r2 = "rw"
            r1.<init>(r7, r2)     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L24 java.io.FileNotFoundException -> L30
            r3.mRandomAccessFile = r1     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L24 java.io.FileNotFoundException -> L30
            r1.seek(r4)     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L24 java.io.FileNotFoundException -> L30
            java.io.RandomAccessFile r4 = r3.mRandomAccessFile     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L24 java.io.FileNotFoundException -> L30
            r4.write(r6)     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L24 java.io.FileNotFoundException -> L30
            java.io.RandomAccessFile r4 = r3.mRandomAccessFile
            if (r4 == 0) goto L20
            r4.close()     // Catch: java.io.IOException -> L1b
            goto L20
        L1b:
            java.lang.String r4 = com.tencent.thumbplayer.datatransport.resourceloader.TPAssetResourceLoadingDataRequest.TAG
            com.tencent.thumbplayer.utils.TPLogUtil.e(r4, r0)
        L20:
            r4 = 1
            goto L45
        L22:
            r4 = move-exception
            goto L46
        L24:
            java.lang.String r4 = com.tencent.thumbplayer.datatransport.resourceloader.TPAssetResourceLoadingDataRequest.TAG     // Catch: java.lang.Throwable -> L22
            java.lang.String r5 = "fail to write data"
            com.tencent.thumbplayer.utils.TPLogUtil.e(r4, r5)     // Catch: java.lang.Throwable -> L22
            java.io.RandomAccessFile r4 = r3.mRandomAccessFile
            if (r4 == 0) goto L44
            goto L3b
        L30:
            java.lang.String r4 = com.tencent.thumbplayer.datatransport.resourceloader.TPAssetResourceLoadingDataRequest.TAG     // Catch: java.lang.Throwable -> L22
            java.lang.String r5 = "file not found"
            com.tencent.thumbplayer.utils.TPLogUtil.e(r4, r5)     // Catch: java.lang.Throwable -> L22
            java.io.RandomAccessFile r4 = r3.mRandomAccessFile
            if (r4 == 0) goto L44
        L3b:
            r4.close()     // Catch: java.io.IOException -> L3f
            goto L44
        L3f:
            java.lang.String r4 = com.tencent.thumbplayer.datatransport.resourceloader.TPAssetResourceLoadingDataRequest.TAG
            com.tencent.thumbplayer.utils.TPLogUtil.e(r4, r0)
        L44:
            r4 = 0
        L45:
            return r4
        L46:
            java.io.RandomAccessFile r5 = r3.mRandomAccessFile
            if (r5 == 0) goto L53
            r5.close()     // Catch: java.io.IOException -> L4e
            goto L53
        L4e:
            java.lang.String r5 = com.tencent.thumbplayer.datatransport.resourceloader.TPAssetResourceLoadingDataRequest.TAG
            com.tencent.thumbplayer.utils.TPLogUtil.e(r5, r0)
        L53:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.thumbplayer.datatransport.resourceloader.TPAssetResourceLoadingDataRequest.writeDataToPath(long, byte[], java.lang.String):boolean");
    }

    @Override // com.tencent.thumbplayer.api.resourceloader.ITPAssetResourceLoadingDataRequest
    public long getCurrentOffset() {
        this.mLock.readLock().lock();
        long j16 = this.mCurrentOffset;
        this.mLock.readLock().unlock();
        return j16;
    }

    public int getDataReadyLength(long j16) {
        this.mLock.readLock().lock();
        long j17 = this.mRealOffset;
        this.mLock.readLock().unlock();
        if (j16 >= j17) {
            return -1;
        }
        if (j16 >= this.mRequestedOffset) {
            return (int) (j17 - j16);
        }
        TPLogUtil.e(TAG, "Offset less than mRequestedOffset");
        return -1;
    }

    @Override // com.tencent.thumbplayer.api.resourceloader.ITPAssetResourceLoadingDataRequest
    public int getRequestNum() {
        return this.mRequestNum;
    }

    @Override // com.tencent.thumbplayer.api.resourceloader.ITPAssetResourceLoadingDataRequest
    public long getRequestedLength() {
        return this.mRequestedLength;
    }

    @Override // com.tencent.thumbplayer.api.resourceloader.ITPAssetResourceLoadingDataRequest
    public long getRequestedOffset() {
        return this.mRequestedOffset;
    }

    @Override // com.tencent.thumbplayer.api.resourceloader.ITPAssetResourceLoadingDataRequest
    public void notifyDataReady(long j16, long j17) {
        long j18 = j17 + j16;
        long j19 = this.mRequestedOffset;
        if (j18 > this.mRequestedLength + j19) {
            TPLogUtil.e(TAG, "data exceed the max request offset");
            return;
        }
        if (j16 < j19) {
            TPLogUtil.w(TAG, "the notify data offset is less than request offset");
        }
        if (j18 < this.mCurrentOffset) {
            TPLogUtil.e(TAG, "data not reach current offset");
            return;
        }
        this.mLock.writeLock().lock();
        this.mCurrentOffset = j18;
        this.mRealOffset = j18;
        this.mLock.writeLock().unlock();
    }

    public void release() {
        EventHandler eventHandler = this.mEventHandler;
        if (eventHandler != null) {
            eventHandler.removeCallbacksAndMessages(null);
            this.mEventHandler = null;
        }
    }

    @Override // com.tencent.thumbplayer.api.resourceloader.ITPAssetResourceLoadingDataRequest
    public void respondWithData(byte[] bArr) {
        if (this.mReadyDataTotalSize > this.mRequestedLength) {
            TPLogUtil.i(TAG, "respond full data");
            return;
        }
        int length = bArr.length;
        DataWriteParams dataWriteParams = new DataWriteParams();
        dataWriteParams.writeOffset = this.mCurrentOffset;
        dataWriteParams.data = bArr;
        internalMessage(256, length, 0, dataWriteParams);
        TPLogUtil.i(TAG, "respond data from:" + this.mCurrentOffset + ", dataLength:" + length);
        this.mLock.writeLock().lock();
        long j16 = (long) length;
        this.mCurrentOffset = this.mCurrentOffset + j16;
        this.mReadyDataTotalSize = this.mReadyDataTotalSize + j16;
        this.mLock.writeLock().unlock();
    }

    public void setDataWritePath(String str) {
        this.mDataWritePath = str;
    }

    public void setDataWriteThreadLooper(Looper looper) {
        this.mEventHandler = new EventHandler(looper);
    }

    public void setRequestNum(int i16) {
        this.mRequestNum = i16;
    }
}
