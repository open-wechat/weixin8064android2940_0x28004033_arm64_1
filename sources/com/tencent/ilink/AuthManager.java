package com.tencent.ilink;

import com.tencent.ilink.auth.IlinkCancelOAuthRequest;
import com.tencent.ilink.auth.IlinkCheckLoginQrCodeResponse;
import com.tencent.ilink.auth.IlinkDeviceLoginRequest;
import com.tencent.ilink.auth.IlinkDeviceLoginResponse;
import com.tencent.ilink.auth.IlinkFaceExtVerifyRequest;
import com.tencent.ilink.auth.IlinkFaceExtVerifyResponse;
import com.tencent.ilink.auth.IlinkFaceRecognizeConfigRequest;
import com.tencent.ilink.auth.IlinkFaceRecognizeConfigResponse;
import com.tencent.ilink.auth.IlinkFaceRecognizeRequest;
import com.tencent.ilink.auth.IlinkFaceRecognizeResponse;
import com.tencent.ilink.auth.IlinkGetLoginQrCodeRequest;
import com.tencent.ilink.auth.IlinkGetLoginQrCodeResponse;
import com.tencent.ilink.auth.IlinkGetOAuthCodeRequest;
import com.tencent.ilink.auth.IlinkGetOAuthCodeResponse;
import com.tencent.ilink.auth.IlinkLoginRequest;
import com.tencent.ilink.auth.IlinkLoginResponse;
import com.tencent.ilink.auth.IlinkLoginType;
import com.tencent.ilink.auth.IlinkUserInfo;
import com.tencent.ilink.base.IlinkAuthConfig;
import com.tencent.wechat.zidl2.DestructorThread;
import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;
import com.tencent.wechat.zidl2.ZidlUtil;

/* loaded from: classes14.dex */
public class AuthManager extends ZidlBaseCaller {
    private Destructor destructor;
    ZIDL_AbazQF26K jniCaller = new ZIDL_AbazQF26K();

    public interface CancelOAuthCallback {
        void complete(int i16);
    }

    public interface CheckLoginQrCodeCallback {
        void complete(int i16, IlinkCheckLoginQrCodeResponse ilinkCheckLoginQrCodeResponse);
    }

    public static class Destructor extends DestructorThread.Destructor {
        long nativeHandler;
        public String zidlIdentity;
        public String zidlSvrIdentity;

        public Destructor(Object obj, long j16) {
            super(obj);
        }

        @Override // com.tencent.wechat.zidl2.DestructorThread.Destructor
        public void destruct() {
            ZIDL_AbazQF26K.ZIDL_AbazQF26D(this.nativeHandler, this.zidlIdentity, this.zidlSvrIdentity);
        }
    }

    public interface DeviceLoginCallback {
        void complete(int i16, IlinkDeviceLoginResponse ilinkDeviceLoginResponse);
    }

    public interface FaceExtVerifyCallback {
        void complete(int i16, IlinkFaceExtVerifyResponse ilinkFaceExtVerifyResponse);
    }

    public interface FaceRecognizeCallback {
        void complete(int i16, IlinkFaceRecognizeResponse ilinkFaceRecognizeResponse);
    }

    public interface FaceRecognizeConfigCallback {
        void complete(int i16, IlinkFaceRecognizeConfigResponse ilinkFaceRecognizeConfigResponse);
    }

    public interface GetLoginQrCodeCallback {
        void complete(int i16, IlinkGetLoginQrCodeResponse ilinkGetLoginQrCodeResponse);
    }

    public interface GetOAuthCodeCallback {
        void complete(int i16, IlinkGetOAuthCodeResponse ilinkGetOAuthCodeResponse);
    }

    public interface LoginCallback {
        void complete(IlinkLoginType ilinkLoginType, int i16, IlinkLoginResponse ilinkLoginResponse);
    }

    public interface LogoutCallback {
        void complete(int i16);
    }

    public AuthManager(ZidlBaseCaller.ObjConstructorKey objConstructorKey, String str, String str2, long j16) {
        this.zidlCreateName = str;
        this.zidlSvrIdentity = str2;
        this.refCntManagerHandler = j16;
        ZidlLibraryLoader.getInstance().loadLibrary("ilink2", "ilink2");
        this.jniCaller.ZIDL_AbazQF26C(this, this.zidlCreateName, this.zidlSvrIdentity, null);
    }

    public static AuthManager buildZidlObjForHolder(String str, String str2, long j16) {
        return new AuthManager(new ZidlBaseCaller.ObjConstructorKey(), str, str2, j16);
    }

    public void cancelAllTask() {
        this.jniCaller.ZIDL_P(this.nativeHandler);
    }

    public void cancelOAuthAsync(IlinkCancelOAuthRequest ilinkCancelOAuthRequest, CancelOAuthCallback cancelOAuthCallback) {
        this.jniCaller.ZIDL_OV(this.nativeHandler, cancelOAuthCallback, ilinkCancelOAuthRequest.toByteArrayOrNull());
    }

    public void checkLoginQrCodeAsync(CheckLoginQrCodeCallback checkLoginQrCodeCallback) {
        this.jniCaller.ZIDL_MV(this.nativeHandler, checkLoginQrCodeCallback);
    }

    public void deviceLoginAsync(IlinkDeviceLoginRequest ilinkDeviceLoginRequest, DeviceLoginCallback deviceLoginCallback) {
        this.jniCaller.ZIDL_FV(this.nativeHandler, deviceLoginCallback, ilinkDeviceLoginRequest.toByteArrayOrNull());
    }

    public void faceExtVerifyAsync(IlinkFaceExtVerifyRequest ilinkFaceExtVerifyRequest, FaceExtVerifyCallback faceExtVerifyCallback) {
        this.jniCaller.ZIDL_KV(this.nativeHandler, faceExtVerifyCallback, ilinkFaceExtVerifyRequest.toByteArrayOrNull());
    }

    public void faceRecognizeAsync(IlinkFaceRecognizeRequest ilinkFaceRecognizeRequest, FaceRecognizeCallback faceRecognizeCallback) {
        this.jniCaller.ZIDL_JV(this.nativeHandler, faceRecognizeCallback, ilinkFaceRecognizeRequest.toByteArrayOrNull());
    }

    public void faceRecognizeConfigAsync(IlinkFaceRecognizeConfigRequest ilinkFaceRecognizeConfigRequest, FaceRecognizeConfigCallback faceRecognizeConfigCallback) {
        this.jniCaller.ZIDL_IV(this.nativeHandler, faceRecognizeConfigCallback, ilinkFaceRecognizeConfigRequest.toByteArrayOrNull());
    }

    public void getLoginQrCodeAsync(IlinkGetLoginQrCodeRequest ilinkGetLoginQrCodeRequest, GetLoginQrCodeCallback getLoginQrCodeCallback) {
        this.jniCaller.ZIDL_LV(this.nativeHandler, getLoginQrCodeCallback, ilinkGetLoginQrCodeRequest.toByteArrayOrNull());
    }

    public void getOAuthCodeAsync(IlinkGetOAuthCodeRequest ilinkGetOAuthCodeRequest, GetOAuthCodeCallback getOAuthCodeCallback) {
        this.jniCaller.ZIDL_NV(this.nativeHandler, getOAuthCodeCallback, ilinkGetOAuthCodeRequest.toByteArrayOrNull());
    }

    public byte[] getSession() {
        return this.jniCaller.ZIDL_D(this.nativeHandler);
    }

    public void init(IlinkAuthConfig ilinkAuthConfig) {
        this.jniCaller.ZIDL_A(this.nativeHandler, ilinkAuthConfig.toByteArrayOrNull());
    }

    public void loginAsync(IlinkLoginType ilinkLoginType, IlinkLoginRequest ilinkLoginRequest, LoginCallback loginCallback) {
        this.jniCaller.ZIDL_GV(this.nativeHandler, loginCallback, ilinkLoginType.getNumber(), ilinkLoginRequest.toByteArrayOrNull());
    }

    public void logoutAsync(LogoutCallback logoutCallback) {
        this.jniCaller.ZIDL_HV(this.nativeHandler, logoutCallback);
    }

    @Override // com.tencent.wechat.zidl2.ZidlBaseCaller
    public void readyForLifeCycle() {
        Destructor destructor = new Destructor(this, this.nativeHandler);
        this.destructor = destructor;
        destructor.nativeHandler = this.nativeHandler;
        destructor.zidlIdentity = this.zidlIdentity;
        destructor.zidlSvrIdentity = this.zidlSvrIdentity;
    }

    public void updateIlinkToken(String str) {
        this.jniCaller.ZIDL_B(this.nativeHandler, str);
    }

    public void updateSession(byte[] bArr) {
        this.jniCaller.ZIDL_C(this.nativeHandler, bArr);
    }

    public IlinkUserInfo userInfo() {
        return (IlinkUserInfo) ZidlUtil.mmpbUnSerialize(IlinkUserInfo.getDefaultInstance(), this.jniCaller.ZIDL_E(this.nativeHandler));
    }
}
