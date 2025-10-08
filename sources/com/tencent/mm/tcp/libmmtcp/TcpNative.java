package com.tencent.mm.tcp.libmmtcp;

/* loaded from: classes8.dex */
public class TcpNative {
    public static int INIT_ERROR = -1002;
    public static int NEW_TCP_ERROR = -1000;
    public static int REPEAT_INIT_ERROR = -1001;
    public static int SEND_BUFFER_ERROR = -1003;
    public static String TAG = "TcpNative";
    private boolean initCallBackFlag = false;
    volatile long mNativeInst;

    public interface NativeCallBackInterface {
        void onCallBack(long j16, String str);
    }

    public TcpNative(long j16, long j17, long j18) {
        this.mNativeInst = 0L;
        this.mNativeInst = initBindingTcp(j16, j17, j18);
    }

    private native void destoryBindingTcp(long j16);

    private native long initBindingTcp(long j16, long j17, long j18);

    private native int initCallBack(long j16, NativeCallBackInterface nativeCallBackInterface);

    private native void serviceReceive(String str, int i16, String str2);

    private native void testBindingTcp(long j16);

    private native void testBindingTcp2(long j16);

    private native void testBindingTcpServer(long j16);

    private native void updateNativeInterface(long j16, long j17);

    public void destoryTcp() {
        if (this.mNativeInst != -1 && this.initCallBackFlag) {
            this.initCallBackFlag = false;
            destoryBindingTcp(this.mNativeInst);
            this.mNativeInst = -1L;
        }
    }

    public int setCallBack(final NativeCallBackInterface nativeCallBackInterface) {
        if (this.mNativeInst == -1) {
            return NEW_TCP_ERROR;
        }
        if (this.initCallBackFlag) {
            return REPEAT_INIT_ERROR;
        }
        int iInitCallBack = initCallBack(this.mNativeInst, new NativeCallBackInterface(this) { // from class: com.tencent.mm.tcp.libmmtcp.TcpNative.1
            @Override // com.tencent.mm.tcp.libmmtcp.TcpNative.NativeCallBackInterface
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
        testBindingTcp(this.mNativeInst);
    }

    public void testBind2() {
        if (this.mNativeInst == -1) {
            return;
        }
        testBindingTcp(this.mNativeInst);
    }

    public void testBindServer() {
        if (this.mNativeInst == -1) {
            return;
        }
        testBindingTcpServer(this.mNativeInst);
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
