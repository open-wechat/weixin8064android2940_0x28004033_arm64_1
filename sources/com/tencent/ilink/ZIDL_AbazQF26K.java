package com.tencent.ilink;

import com.tencent.ilink.AuthManager;
import com.tencent.ilink.auth.IlinkCheckLoginQrCodeResponse;
import com.tencent.ilink.auth.IlinkDeviceLoginResponse;
import com.tencent.ilink.auth.IlinkFaceExtVerifyResponse;
import com.tencent.ilink.auth.IlinkFaceRecognizeConfigResponse;
import com.tencent.ilink.auth.IlinkFaceRecognizeResponse;
import com.tencent.ilink.auth.IlinkGetLoginQrCodeResponse;
import com.tencent.ilink.auth.IlinkGetOAuthCodeResponse;
import com.tencent.ilink.auth.IlinkLoginResponse;
import com.tencent.ilink.auth.IlinkLoginType;
import com.tencent.wechat.zidl2.ZidlUtil;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes14.dex */
class ZIDL_AbazQF26K {
    private static final AtomicLong taskId = new AtomicLong(0);

    public static long GenTaskId() {
        return taskId.incrementAndGet();
    }

    public static native void ZIDL_AbazQF26D(long j16, String str, String str2);

    private void ZIDL_FX(Object obj, int i16, byte[] bArr) {
        ((AuthManager.DeviceLoginCallback) obj).complete(i16, (IlinkDeviceLoginResponse) ZidlUtil.mmpbUnSerialize(IlinkDeviceLoginResponse.getDefaultInstance(), bArr));
    }

    private void ZIDL_GX(Object obj, int i16, int i17, byte[] bArr) {
        ((AuthManager.LoginCallback) obj).complete(IlinkLoginType.forNumber(i16), i17, (IlinkLoginResponse) ZidlUtil.mmpbUnSerialize(IlinkLoginResponse.getDefaultInstance(), bArr));
    }

    private void ZIDL_HX(Object obj, int i16) {
        ((AuthManager.LogoutCallback) obj).complete(i16);
    }

    private void ZIDL_IX(Object obj, int i16, byte[] bArr) {
        ((AuthManager.FaceRecognizeConfigCallback) obj).complete(i16, (IlinkFaceRecognizeConfigResponse) ZidlUtil.mmpbUnSerialize(IlinkFaceRecognizeConfigResponse.getDefaultInstance(), bArr));
    }

    private void ZIDL_JX(Object obj, int i16, byte[] bArr) {
        ((AuthManager.FaceRecognizeCallback) obj).complete(i16, (IlinkFaceRecognizeResponse) ZidlUtil.mmpbUnSerialize(IlinkFaceRecognizeResponse.getDefaultInstance(), bArr));
    }

    private void ZIDL_KX(Object obj, int i16, byte[] bArr) {
        ((AuthManager.FaceExtVerifyCallback) obj).complete(i16, (IlinkFaceExtVerifyResponse) ZidlUtil.mmpbUnSerialize(IlinkFaceExtVerifyResponse.getDefaultInstance(), bArr));
    }

    private void ZIDL_LX(Object obj, int i16, byte[] bArr) {
        ((AuthManager.GetLoginQrCodeCallback) obj).complete(i16, (IlinkGetLoginQrCodeResponse) ZidlUtil.mmpbUnSerialize(IlinkGetLoginQrCodeResponse.getDefaultInstance(), bArr));
    }

    private void ZIDL_MX(Object obj, int i16, byte[] bArr) {
        ((AuthManager.CheckLoginQrCodeCallback) obj).complete(i16, (IlinkCheckLoginQrCodeResponse) ZidlUtil.mmpbUnSerialize(IlinkCheckLoginQrCodeResponse.getDefaultInstance(), bArr));
    }

    private void ZIDL_NX(Object obj, int i16, byte[] bArr) {
        ((AuthManager.GetOAuthCodeCallback) obj).complete(i16, (IlinkGetOAuthCodeResponse) ZidlUtil.mmpbUnSerialize(IlinkGetOAuthCodeResponse.getDefaultInstance(), bArr));
    }

    private void ZIDL_OX(Object obj, int i16) {
        ((AuthManager.CancelOAuthCallback) obj).complete(i16);
    }

    public native void ZIDL_A(long j16, byte[] bArr);

    public native void ZIDL_AbazQF26C(Object obj, String str, String str2, Object obj2);

    public native void ZIDL_B(long j16, String str);

    public native void ZIDL_C(long j16, byte[] bArr);

    public native byte[] ZIDL_D(long j16);

    public native byte[] ZIDL_E(long j16);

    public native void ZIDL_FV(long j16, Object obj, byte[] bArr);

    public native void ZIDL_GV(long j16, Object obj, int i16, byte[] bArr);

    public native void ZIDL_HV(long j16, Object obj);

    public native void ZIDL_IV(long j16, Object obj, byte[] bArr);

    public native void ZIDL_JV(long j16, Object obj, byte[] bArr);

    public native void ZIDL_KV(long j16, Object obj, byte[] bArr);

    public native void ZIDL_LV(long j16, Object obj, byte[] bArr);

    public native void ZIDL_MV(long j16, Object obj);

    public native void ZIDL_NV(long j16, Object obj, byte[] bArr);

    public native void ZIDL_OV(long j16, Object obj, byte[] bArr);

    public native void ZIDL_P(long j16);
}
