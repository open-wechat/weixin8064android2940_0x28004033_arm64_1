package com.tencent.wechat.aff;

import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;

/* loaded from: classes14.dex */
public class NetworkSession extends ZidlBaseCaller {
    private static NetworkSession instance = new NetworkSession();
    ZIDL_SoYkPx9_K jniCaller = new ZIDL_SoYkPx9_K();

    public interface C2CDownloadCallback {
        void complete(long j16, IlinkC2CDownloadResult ilinkC2CDownloadResult);
    }

    public interface C2CDownloadOriginCallback {
        void complete(long j16, IlinkC2CDownloadOriginResult ilinkC2CDownloadOriginResult);
    }

    public interface C2CDownloadOriginProgressCallback {
        void onProgress(long j16, long j17, long j18);
    }

    public interface C2CDownloadProgressCallback {
        void onProgress(long j16, long j17, long j18);
    }

    public interface C2CUploadCallback {
        void complete(long j16, IlinkC2CUploadResult ilinkC2CUploadResult);
    }

    public interface C2CUploadProgressCallback {
        void onProgress(long j16, long j17, long j18);
    }

    private NetworkSession() {
        this.zidlCreateName = "aff.NetworkSession@Get";
        ZidlLibraryLoader.getInstance().loadLibrary("iam_common", "aff_biz");
        this.jniCaller.ZIDL_SoYkPx9_C(this, this.zidlCreateName, this.zidlSvrIdentity);
    }

    public static NetworkSession buildZidlObjForHolder(String str, String str2, long j16) {
        return getInstance();
    }

    public static NetworkSession getInstance() {
        return instance;
    }

    public void c2CDownloadAsync(long j16, IlinkC2CDownload ilinkC2CDownload, C2CDownloadProgressCallback c2CDownloadProgressCallback, C2CDownloadCallback c2CDownloadCallback) {
        this.jniCaller.ZIDL_DV(this.nativeHandler, c2CDownloadProgressCallback, c2CDownloadCallback, j16, ilinkC2CDownload.toByteArrayOrNull());
    }

    public void c2CDownloadOriginAsync(long j16, IlinkC2CDownloadOrigin ilinkC2CDownloadOrigin, int i16, C2CDownloadOriginProgressCallback c2CDownloadOriginProgressCallback, C2CDownloadOriginCallback c2CDownloadOriginCallback) {
        this.jniCaller.ZIDL_FV(this.nativeHandler, c2CDownloadOriginProgressCallback, c2CDownloadOriginCallback, j16, ilinkC2CDownloadOrigin.toByteArrayOrNull(), i16);
    }

    public void c2CUploadAsync(long j16, IlinkC2CUpload ilinkC2CUpload, C2CUploadProgressCallback c2CUploadProgressCallback, C2CUploadCallback c2CUploadCallback) {
        this.jniCaller.ZIDL_BV(this.nativeHandler, c2CUploadProgressCallback, c2CUploadCallback, j16, ilinkC2CUpload.toByteArrayOrNull());
    }

    public void cancelC2CDownload(long j16) {
        this.jniCaller.ZIDL_E(this.nativeHandler, j16);
    }

    public void cancelC2CDownloadOrigin(long j16) {
        this.jniCaller.ZIDL_G(this.nativeHandler, j16);
    }

    public void cancelC2CUpload(long j16) {
        this.jniCaller.ZIDL_C(this.nativeHandler, j16);
    }

    public long genTaskId() {
        return this.jniCaller.ZIDL_A(this.nativeHandler);
    }
}
