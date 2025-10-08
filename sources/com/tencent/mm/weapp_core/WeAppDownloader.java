package com.tencent.mm.weapp_core;

import com.tencent.tmassistantsdk.openSDK.OpenSDKTool4Assistant;
import gl.d4;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0017\b'\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007J\b\u0010\b\u001a\u00020\u0007H\u0004J\t\u0010\t\u001a\u00020\u0005H\u0082 J\u0011\u0010\n\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H\u0082 J)\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0082 J1\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0010H\u0082 J\u0019\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005H\u0082 J\u0019\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\rH\u0082 J\u001e\u0010\u0019\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010J&\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0010J\u000e\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0005J\u000e\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\rJ \u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\rH$J \u0010 \u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\rH$J\u0010\u0010#\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0005H$J \u0010$\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u0005H$R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006'"}, d2 = {"Lcom/tencent/mm/weapp_core/WeAppDownloader;", "", "<init>", "()V", "nativePtr", "", "dispose", "", "finalize", "nativeInit", "nativeDispose", "JK42mFnxF", "userAgent", "", "cacheDir", "verifyUserCa", "", "JT8Od2qkf", "url", "downloadFilePath", "timeoutMs", "resumeBreakpoint", "J4vLEHlOt", d4.COL_ID, "JqOrPEyQq", "initialize", "download", "downloadFinished", "preConnect", "onSuccess", "statusCode", "negotiatedProtocol", "onFailed", OpenSDKTool4Assistant.EXTRA_ERROR_CODE, "errorMessage", "onCanceled", "onProgress", "totalSize", "downloadedSize", "weapp_core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes8.dex */
public abstract class WeAppDownloader {
    private long nativePtr;

    public WeAppDownloader() {
        long jNativeInit = nativeInit();
        this.nativePtr = jNativeInit;
        if (!(jNativeInit != 0)) {
            throw new IllegalStateException("Check failed.".toString());
        }
    }

    private final native void J4vLEHlOt(long nativePtr, long id6);

    private final native void JK42mFnxF(long nativePtr, String userAgent, String cacheDir, boolean verifyUserCa);

    private final native long JT8Od2qkf(long nativePtr, String url, String downloadFilePath, long timeoutMs, boolean resumeBreakpoint);

    private final native void JqOrPEyQq(long nativePtr, String url);

    private final native void nativeDispose(long nativePtr);

    private final native long nativeInit();

    public final void dispose() {
        long j16 = this.nativePtr;
        if (j16 != 0) {
            nativeDispose(j16);
            this.nativePtr = 0L;
        }
    }

    public final long download(String url, String downloadFilePath, long timeoutMs, boolean resumeBreakpoint) {
        o.g(url, "url");
        o.g(downloadFilePath, "downloadFilePath");
        return JT8Od2qkf(this.nativePtr, url, downloadFilePath, timeoutMs, resumeBreakpoint);
    }

    public final void downloadFinished(long id6) {
        J4vLEHlOt(this.nativePtr, id6);
    }

    public final void finalize() {
        dispose();
    }

    public final void initialize(String userAgent, String cacheDir, boolean verifyUserCa) {
        o.g(userAgent, "userAgent");
        o.g(cacheDir, "cacheDir");
        JK42mFnxF(this.nativePtr, userAgent, cacheDir, verifyUserCa);
    }

    public abstract void onCanceled(long id6);

    public abstract void onFailed(long id6, long errorCode, String errorMessage);

    public abstract void onProgress(long id6, long totalSize, long downloadedSize);

    public abstract void onSuccess(long id6, long statusCode, String negotiatedProtocol);

    public final void preConnect(String url) {
        o.g(url, "url");
        JqOrPEyQq(this.nativePtr, url);
    }
}
