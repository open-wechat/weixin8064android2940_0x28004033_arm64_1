package com.tencent.tmassistantsdk.downloadservice;

import android.os.Looper;
import android.text.TextUtils;
import com.tencent.mm.ipcinvoker.w0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import com.tencent.tmassistantsdk.protocol.jce.DownloadChunkLogInfo;
import com.tencent.tmassistantsdk.storage.TMAssistantFile;
import com.tencent.tmassistantsdk.util.GlobalUtil;
import com.tencent.tmassistantsdk.util.TMLog;
import java.util.Map;
import oa.b;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpGet;

/* loaded from: classes11.dex */
public class DownloadTask {
    public static final String AD_INJECT_KEY_PREFIX = "ad-inject-apk-offset:";
    public static final String TAG = "_DownloadTask";
    protected DownloadInfo mDownloadInfo;
    private String mRequestUrl;
    TMAssistantFile mSaveFile;
    protected boolean mStopTask = false;
    HttpClient mHttpClient = null;
    HttpGet mHttpGet = null;
    protected final byte[] mRecvBuf = new byte[4096];
    protected final int mTaskId = GlobalUtil.getMemUUID();
    private String startDownloadNetType = "wifi";
    private boolean mIsRedirect = false;

    public DownloadTask(DownloadInfo downloadInfo) {
        this.mDownloadInfo = null;
        this.mDownloadInfo = downloadInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelInWorkThread() {
        this.mStopTask = true;
        HttpGet httpGet = this.mHttpGet;
        if (httpGet == null || httpGet.isAborted()) {
            return;
        }
        this.mHttpGet.abort();
    }

    private void handleResponseCode(HttpResponse httpResponse, DownloadChunkLogInfo downloadChunkLogInfo) throws Throwable {
        int statusCode = httpResponse.getStatusLine().getStatusCode();
        TMLog.i(TAG, "httpResponseCode = " + statusCode + " " + Thread.currentThread().getName());
        downloadChunkLogInfo.readHeaderTime = System.currentTimeMillis();
        downloadChunkLogInfo.responseHttpCode = statusCode;
        if (statusCode == 200 || statusCode == 206) {
            this.mDownloadInfo.mRetryCnt = 0;
        }
        if (statusCode == 200) {
            Header[] headers = httpResponse.getHeaders("Content-Type");
            if (headers != null && headers.length > 0) {
                if (this.mDownloadInfo.mContentType.equals("resource/tm.android.unknown")) {
                    this.mDownloadInfo.mFileName = DownloadHelper.renameAPKFileName(this.mDownloadInfo.mFileName);
                } else {
                    String value = headers[0].getValue();
                    if (!TextUtils.isEmpty(value) && value.startsWith(MimeTypes.BASE_TYPE_TEXT)) {
                        throw new StopRequestException(708, "Return contenttype = text " + Thread.currentThread().getName());
                    }
                    renameApkFileName(httpResponse);
                }
            }
            onReceivedResponseData(httpResponse, downloadChunkLogInfo);
            return;
        }
        if (statusCode == 206) {
            if (this.mDownloadInfo.mContentType.equals("resource/tm.android.unknown")) {
                this.mDownloadInfo.mFileName = DownloadHelper.renameAPKFileName(this.mDownloadInfo.mFileName);
            } else {
                renameApkFileName(httpResponse);
            }
            onReceivedResponseData(httpResponse, downloadChunkLogInfo);
            return;
        }
        if (statusCode != 307) {
            if (statusCode == 416) {
                throw new StopRequestException(statusCode, "HTTP response code error, code = " + statusCode);
            }
            if (statusCode == 500) {
                throw new StopRequestException(statusCode, "HTTP response code error, code = " + statusCode);
            }
            if (statusCode == 503) {
                throw new StopRequestException(statusCode, "HTTP response code error, code = " + statusCode);
            }
            switch (statusCode) {
                case 301:
                case 302:
                case 303:
                    break;
                default:
                    throw new StopRequestException(statusCode, "HTTP response code error, code = " + statusCode);
            }
        }
        if (this.mDownloadInfo.mRedirectCnt > 5) {
            TMLog.i(TAG, "mRedirectCnt = " + this.mDownloadInfo.mRedirectCnt + ",MAX_REDIRESTS = 5");
            throw new StopRequestException(709, "Redirect cnt many times.");
        }
        Header firstHeader = httpResponse.getFirstHeader(b.LOCATION);
        if (firstHeader == null) {
            TMLog.e(TAG, "location header is null. httpResponseCode = " + statusCode);
            throw new StopRequestException(702, "location header is null. httpResponseCode = " + statusCode);
        }
        String value2 = firstHeader.getValue();
        TMLog.i(TAG, "jumpURL = " + value2);
        if (DownloadHelper.isValidURL(value2)) {
            this.mRequestUrl = DownloadHelper.correctURL(value2);
            this.mIsRedirect = true;
            this.mDownloadInfo.mRedirectCnt++;
            return;
        }
        throw new StopRequestException(700, "Jump url is not valid. httpResponseCode = " + statusCode + " url: " + value2);
    }

    private void onDownloadError(Throwable th6) {
        if (th6 != null) {
            m2.n(TAG, th6, "", new Object[0]);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:119:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0369, code lost:
    
        r2 = r26.mSaveFile;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x036b, code lost:
    
        if (r2 == null) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x036d, code lost:
    
        r2.close();
        r26.mSaveFile = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0373, code lost:
    
        r28.receiveDataSize = r4;
        r0 = r27.getFirstHeader("X-COS-META-EDGEPACK-OFFSET");
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x037d, code lost:
    
        if (r0 == null) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0381, code lost:
    
        if (r26.mDownloadInfo == null) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0383, code lost:
    
        r0 = r17 + r0.getValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0399, code lost:
    
        if (r0.length() <= 0) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x039b, code lost:
    
        r2 = com.tencent.mm.sdk.platformtools.r4.I("ad-apk-inject-mmkv", 2, null);
        r3 = com.tencent.tmassistantsdk.downloadservice.DownloadTask.AD_INJECT_KEY_PREFIX + r26.mDownloadInfo.mURL;
        r2.putString(r3, r0);
        com.tencent.mm.sdk.platformtools.m2.j(com.tencent.tmassistantsdk.downloadservice.DownloadTask.TAG, "inject info to mmkv, key = " + r3 + "   value = " + r0, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x03d2, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0207 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0369 A[EDGE_INSN: B:115:0x0369->B:75:0x0369 BREAK  A[LOOP:0: B:105:0x01ff->B:70:0x0319], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void onReceivedResponseData(org.apache.http.HttpResponse r27, com.tencent.tmassistantsdk.protocol.jce.DownloadChunkLogInfo r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1048
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.tmassistantsdk.downloadservice.DownloadTask.onReceivedResponseData(org.apache.http.HttpResponse, com.tencent.tmassistantsdk.protocol.jce.DownloadChunkLogInfo):void");
    }

    private void renameApkFileName(HttpResponse httpResponse) {
        String strGenAPKFileName;
        if (httpResponse != null && this.mDownloadInfo.mContentType.equals("application/vnd.android.package-archive")) {
            Header[] headers = httpResponse.getHeaders("Content-Disposition");
            if (headers == null || headers.length <= 0) {
                strGenAPKFileName = DownloadHelper.genAPKFileName(this.mDownloadInfo.mRequestURL);
            } else {
                String value = headers[0].getValue();
                TMLog.i(TAG, "headerFileName = " + value);
                if (TextUtils.isEmpty(value) || !value.contains("filename=\"")) {
                    strGenAPKFileName = DownloadHelper.genAPKFileName(this.mDownloadInfo.mRequestURL);
                } else {
                    String strSubstring = value.substring(value.indexOf("filename=\"") + 10);
                    if (TextUtils.isEmpty(strSubstring)) {
                        strGenAPKFileName = null;
                    } else {
                        strGenAPKFileName = strSubstring.substring(0, strSubstring.indexOf("\""));
                        TMLog.i(TAG, "header file Name =" + strGenAPKFileName);
                    }
                }
            }
            if (TextUtils.isEmpty(strGenAPKFileName)) {
                return;
            }
            this.mDownloadInfo.mFileName = DownloadHelper.correctFileName(DownloadHelper.decodeFileName(strGenAPKFileName));
        }
    }

    private void setExtraHeaderParam(HttpGet httpGet, Map<String, String> map) {
        if (httpGet == null || map == null || map.size() <= 0) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            httpGet.addHeader(entry.getKey(), entry.getValue());
        }
    }

    private void setRangeHeader(HttpGet httpGet, DownloadChunkLogInfo downloadChunkLogInfo) {
        long totalSize;
        String netStatus = DownloadHelper.getNetStatus();
        this.mDownloadInfo.mNetType = netStatus;
        if (TextUtils.isEmpty(netStatus) || (!netStatus.contains("wap") && (!netStatus.contains("net") || this.mDownloadInfo.mRetryCnt <= 0))) {
            String str = "bytes=" + this.mDownloadInfo.mReceivedBytes + "-";
            httpGet.addHeader("range", str);
            TMLog.d(TAG, "set range header: " + str);
            downloadChunkLogInfo.responseContentLength = this.mDownloadInfo.getTotalSize();
            downloadChunkLogInfo.requestRanagePosition = this.mDownloadInfo.mReceivedBytes;
            downloadChunkLogInfo.requestRanageSize = 0L;
            return;
        }
        try {
            int splitSizeInBytes = DownloadSetting.getSplitSizeInBytes(netStatus);
            DownloadInfo downloadInfo = this.mDownloadInfo;
            long j16 = downloadInfo.mReceivedBytes;
            if (downloadInfo.getTotalSize() > 0) {
                DownloadInfo downloadInfo2 = this.mDownloadInfo;
                totalSize = (downloadInfo2.mReceivedBytes + splitSizeInBytes) - 1;
                if (totalSize >= downloadInfo2.getTotalSize()) {
                    totalSize = this.mDownloadInfo.getTotalSize() - 1;
                }
            } else {
                totalSize = splitSizeInBytes - 1;
            }
            String str2 = "bytes=" + j16 + "-" + totalSize;
            httpGet.addHeader("range", str2);
            TMLog.d(TAG, "set range header: " + str2);
            downloadChunkLogInfo.responseContentLength = this.mDownloadInfo.getTotalSize();
            downloadChunkLogInfo.requestRanagePosition = j16;
            downloadChunkLogInfo.requestRanageSize = splitSizeInBytes;
        } catch (UnsupportedOperationException e16) {
            m2.n(TAG, e16, "", new Object[0]);
        }
    }

    private boolean shouldRetryConnect() throws InterruptedException {
        boolean z16 = false;
        if (this.mStopTask) {
            TMLog.i(TAG, "mStopTask = " + this.mStopTask);
            return false;
        }
        try {
            Thread.sleep(5000L);
        } catch (InterruptedException unused) {
        }
        if (!DownloadHelper.isNetworkConncted()) {
            int i16 = 0;
            while (!DownloadHelper.isNetworkConncted() && i16 < 5) {
                i16++;
                try {
                    Thread.sleep(10000L);
                } catch (InterruptedException unused2) {
                    this.mDownloadInfo.mDownloadFailedErrCode = 600;
                }
            }
        }
        if (!DownloadHelper.isNetworkConncted()) {
            TMLog.i(TAG, "network unconnected");
            return false;
        }
        if (!DownloadHelper.getNetStatus().equalsIgnoreCase("wifi") && !DownloadHelper.getNetStatus().equalsIgnoreCase(this.startDownloadNetType)) {
            TMLog.i(TAG, "not equal netType, current: " + DownloadHelper.getNetStatus() + ", startNetType: " + this.startDownloadNetType);
            return false;
        }
        if (this.mDownloadInfo.hasRetryChance()) {
            DownloadInfo downloadInfo = this.mDownloadInfo;
            downloadInfo.mRetryCnt++;
            downloadInfo.mRedirectCnt = 0;
            try {
                Thread.sleep(5000L);
                z16 = true;
            } catch (InterruptedException unused3) {
                this.mDownloadInfo.mDownloadFailedErrCode = 600;
            }
        }
        TMLog.i(TAG, "shouldRetryConnect(" + z16 + "), retryCnt = " + this.mDownloadInfo.mRetryCnt);
        return z16;
    }

    private boolean verifyTotalLen(HttpResponse httpResponse, HttpEntity httpEntity) {
        if (httpResponse.getStatusLine().getStatusCode() == 200) {
            long contentLength = httpEntity.getContentLength();
            TMLog.i(TAG, "verifyTotalLen,totalLen = " + contentLength + "mRequestFileSize = " + this.mDownloadInfo.mRequestFileSize);
            return contentLength != -1 && (this.mDownloadInfo.mRequestFileSize.longValue() <= 0 || contentLength == this.mDownloadInfo.mRequestFileSize.longValue());
        }
        if (httpResponse.getStatusLine().getStatusCode() != 206) {
            return true;
        }
        long totalSize = ByteRange.getTotalSize(httpResponse.getFirstHeader("content-range").getValue());
        TMLog.i(TAG, "verifyTotalLen,totalLen = " + totalSize + "mRequestFileSize = " + this.mDownloadInfo.mRequestFileSize);
        return totalSize != -1 && (this.mDownloadInfo.mRequestFileSize.longValue() <= 0 || totalSize == this.mDownloadInfo.mRequestFileSize.longValue());
    }

    public void cancel() {
        TMLog.i(TAG, "DownloadTask::cancel url: " + this.mDownloadInfo.mURL);
        if (Thread.currentThread().getId() == Looper.getMainLooper().getThread().getId()) {
            w0.b(new Runnable() { // from class: com.tencent.tmassistantsdk.downloadservice.DownloadTask.1
                @Override // java.lang.Runnable
                public void run() {
                    DownloadTask.this.cancelInWorkThread();
                }
            });
        } else {
            cancelInWorkThread();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:151:0x0369 A[PHI: r1
  0x0369: PHI (r1v34 com.tencent.tmassistantsdk.storage.TMAssistantFile) = (r1v22 com.tencent.tmassistantsdk.storage.TMAssistantFile), (r1v40 com.tencent.tmassistantsdk.storage.TMAssistantFile) binds: [B:150:0x0367, B:133:0x0317] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0476 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0016 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0263  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void exec(java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 1307
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.tmassistantsdk.downloadservice.DownloadTask.exec(java.lang.String):void");
    }

    public String getDownloadURI() {
        return this.mDownloadInfo.mURL;
    }

    public int getPriority() {
        return this.mDownloadInfo.mPriority;
    }

    public int getTaskId() {
        return this.mTaskId;
    }
}
