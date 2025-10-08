package com.tencent.wechat.aff;

import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;

/* loaded from: classes14.dex */
public class IlinkAuthKeeper extends ZidlBaseCaller {
    private static IlinkAuthKeeper instance = new IlinkAuthKeeper();
    ZIDL_SoYkO8DQK jniCaller = new ZIDL_SoYkO8DQK();

    public interface CheckLoginQrCodeCallback {
        void complete(int i16, int i17);
    }

    public interface LoginCallback {
        void complete(int i16, long j16);
    }

    public interface LogoutCallback {
        void complete(int i16);
    }

    public interface RequestLoginQrcodeCallback {
        void complete(int i16, String str);
    }

    public interface RequireAuthCodeEvent {
        void event();
    }

    public interface TryAutoLoginCallback {
        void complete(int i16, long j16);
    }

    public interface UploadLogCompleteEvent {
        void event(int i16);
    }

    private IlinkAuthKeeper() {
        this.zidlCreateName = "aff.IlinkAuthKeeper@Get";
        ZidlLibraryLoader.getInstance().loadLibrary("iam_common", "aff_biz");
        this.jniCaller.ZIDL_SoYkO8DQC(this, this.zidlCreateName, this.zidlSvrIdentity);
    }

    public static IlinkAuthKeeper buildZidlObjForHolder(String str, String str2, long j16) {
        return getInstance();
    }

    public static IlinkAuthKeeper getInstance() {
        return instance;
    }

    public void checkLoginQrCodeAsync(CheckLoginQrCodeCallback checkLoginQrCodeCallback) {
        this.jniCaller.ZIDL_GV(this.nativeHandler, checkLoginQrCodeCallback);
    }

    public void initialize(String str, int i16, int i17) {
        this.jniCaller.ZIDL_A(this.nativeHandler, str, i16, i17);
    }

    public void loginAsync(LoginCallback loginCallback) {
        this.jniCaller.ZIDL_HV(this.nativeHandler, loginCallback);
    }

    public void logoutAsync(LogoutCallback logoutCallback) {
        this.jniCaller.ZIDL_IV(this.nativeHandler, logoutCallback);
    }

    public void notifyGetAuthCodeComplete(int i16, String str) {
        this.jniCaller.ZIDL_D(this.nativeHandler, i16, str);
    }

    public void requestLoginQrcodeAsync(RequestLoginQrcodeCallback requestLoginQrcodeCallback) {
        this.jniCaller.ZIDL_FV(this.nativeHandler, requestLoginQrcodeCallback);
    }

    public void requestUploadLog(int i16, int i17) {
        this.jniCaller.ZIDL_J(this.nativeHandler, i16, i17);
    }

    public void subscribeRequireAuthCodeEvent(String str, RequireAuthCodeEvent requireAuthCodeEvent) {
        this.jniCaller.subscribeRequireAuthCodeEvent(str, requireAuthCodeEvent);
    }

    public void subscribeUploadLogCompleteEvent(String str, UploadLogCompleteEvent uploadLogCompleteEvent) {
        this.jniCaller.subscribeUploadLogCompleteEvent(str, uploadLogCompleteEvent);
    }

    public void tryAutoLoginAsync(TryAutoLoginCallback tryAutoLoginCallback) {
        this.jniCaller.ZIDL_EV(this.nativeHandler, tryAutoLoginCallback);
    }

    public void unInitialize() {
        this.jniCaller.ZIDL_B(this.nativeHandler);
    }

    public void unsubscribeRequireAuthCodeEvent(String str) {
        this.jniCaller.unsubscribeRequireAuthCodeEvent(str);
    }

    public void unsubscribeUploadLogCompleteEvent(String str) {
        this.jniCaller.unsubscribeUploadLogCompleteEvent(str);
    }
}
