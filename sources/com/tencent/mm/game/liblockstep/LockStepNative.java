package com.tencent.mm.game.liblockstep;

import java.util.HashMap;

/* loaded from: classes8.dex */
public class LockStepNative {
    public static int INIT_ERROR = -1002;
    public static int NEW_LOCKSTEP_ERROR = -1000;
    public static int REPEAT_INIT_ERROR = -1001;
    public static String TAG = "LockStepNative";
    private boolean initCallBackFlag = false;
    volatile long mNativeInst;

    public interface ILockStepListener {
        void onCallBack(long j16, String str);
    }

    public interface ILockStepReportListener {
        int getNetworkType();

        void onIdKeyStat(int[] iArr, int[] iArr2, int[] iArr3);

        void onKvStat(int i16, String str);
    }

    public LockStepNative(long j16, long j17, long j18) {
        this.mNativeInst = 0L;
        this.mNativeInst = initBindingLockStep(j16, j17, j18);
    }

    private native void destoryBindingLockStep(long j16);

    private native long initBindingLockStep(long j16, long j17, long j18);

    private native int initCallBack(long j16, ILockStepListener iLockStepListener, ILockStepReportListener iLockStepReportListener);

    private static native void initConfigLockStep(long j16, HashMap<String, String> map);

    public static native void test();

    private native void testLockStepBinding(long j16);

    private native void updateNativeUdpInterface(long j16, long j17);

    public void destoryLockStep() {
        if (this.mNativeInst != -1 && this.initCallBackFlag) {
            this.initCallBackFlag = false;
            destoryBindingLockStep(this.mNativeInst);
            this.mNativeInst = -1L;
        }
    }

    public void initConfig(HashMap<String, String> map) {
        if (this.mNativeInst == -1) {
            return;
        }
        initConfigLockStep(this.mNativeInst, map);
    }

    public int setCallback(ILockStepListener iLockStepListener, ILockStepReportListener iLockStepReportListener) {
        if (this.mNativeInst == -1) {
            return NEW_LOCKSTEP_ERROR;
        }
        if (this.initCallBackFlag) {
            return REPEAT_INIT_ERROR;
        }
        int iInitCallBack = initCallBack(this.mNativeInst, new a(this, iLockStepListener), new b(this, iLockStepReportListener));
        if (iInitCallBack != 0) {
            return INIT_ERROR;
        }
        this.initCallBackFlag = true;
        return iInitCallBack;
    }

    public void testLockStepBinding() {
        if (this.mNativeInst == -1) {
            return;
        }
        testLockStepBinding(this.mNativeInst);
    }

    public void updateNativeInterface(long j16) {
        if (this.mNativeInst == -1) {
            return;
        }
        updateNativeUdpInterface(this.mNativeInst, j16);
    }
}
