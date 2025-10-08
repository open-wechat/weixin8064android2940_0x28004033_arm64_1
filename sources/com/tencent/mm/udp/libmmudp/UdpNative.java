package com.tencent.mm.udp.libmmudp;

/* loaded from: classes8.dex */
public class UdpNative {
    public static int INIT_ERROR = -1002;
    public static int NEW_UDP_ERROR = -1000;
    public static int REPEAT_INIT_ERROR = -1001;
    public static int SEND_BUFFER_ERROR = -1003;
    public static String TAG = "UdpNative";
    private boolean initCallBackFlag = false;
    volatile long mNativeInst;

    public interface NativeCallBackInterface {
        void onCallBack(long j16, String str);
    }

    public UdpNative(long j16, long j17, long j18) {
        this.mNativeInst = 0L;
        this.mNativeInst = initBindingUdp(j16, j17, j18);
    }

    private native void destoryBindingUdp(long j16);

    private native long initBindingUdp(long j16, long j17, long j18);

    private native int initCallBack(long j16, NativeCallBackInterface nativeCallBackInterface);

    private native void serviceReceive(String str, int i16, String str2);

    private native void testBindingUdp(long j16);

    private native void testBindingUdp2(long j16);

    private native void testBindingUdp3(long j16);

    private native void updateNativeInterface(long j16, long j17);

    public void destoryUdp() {
        if (this.mNativeInst != -1 && this.initCallBackFlag) {
            this.initCallBackFlag = false;
            destoryBindingUdp(this.mNativeInst);
            this.mNativeInst = -1L;
        }
    }

    public int setCallBack(final NativeCallBackInterface nativeCallBackInterface) {
        if (this.mNativeInst == -1) {
            return NEW_UDP_ERROR;
        }
        if (this.initCallBackFlag) {
            return REPEAT_INIT_ERROR;
        }
        int iInitCallBack = initCallBack(this.mNativeInst, new NativeCallBackInterface(this) { // from class: com.tencent.mm.udp.libmmudp.UdpNative.1
            @Override // com.tencent.mm.udp.libmmudp.UdpNative.NativeCallBackInterface
            public void onCallBack(long j16, String str) {
                nativeCallBackInterface.onCallBack(j16, str);
            }
        });
        if (iInitCallBack != 0) {
            return INIT_ERROR;
        }
        this.initCallBackFlag = true;
        return iInitCallBack;
    }

    public void testBind() {
        if (this.mNativeInst == -1) {
            return;
        }
        testBindingUdp(this.mNativeInst);
    }

    public void testBind2() {
        if (this.mNativeInst == -1) {
            return;
        }
        testBindingUdp2(this.mNativeInst);
    }

    public void testBind3() {
        if (this.mNativeInst == -1) {
            return;
        }
        testBindingUdp3(this.mNativeInst);
    }

    public void testServiceReceive(String str, int i16, String str2) {
        if (this.mNativeInst == -1) {
            return;
        }
        serviceReceive(str, i16, str2);
    }

    public void update(long j16) {
        if (this.mNativeInst == -1) {
            return;
        }
        updateNativeInterface(this.mNativeInst, j16);
    }
}
