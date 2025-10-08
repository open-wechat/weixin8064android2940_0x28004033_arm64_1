package com.tencent.mm.websocket.libwcwss;

import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class WcwssNative {
    public static int INIT_ERROR = -1002;
    public static int NEW_WCWSS_ERROR = -1000;
    public static int REPEAT_INIT_ERROR = -1001;
    public static String TAG = "WcwssNative";
    private volatile long mNativeInst = 0;
    private volatile String mStrNativeInst = "0";
    private volatile boolean initCallBackFlag = false;

    public interface IWcWssReportListener {
        int getNetworkType();

        void onIdKeyStat(int[] iArr, int[] iArr2, int[] iArr3);

        void onKvStat(int i16, String str);
    }

    public interface IWcWssWebSocketListener {

        public static class BindAndDnsReturn {
            public String hostIpStr;
            public int resultCode;
        }

        BindAndDnsReturn bindSocketToCellularAndDnsByCellular(int i16, String str);

        int doCertificateVerify(String str, long j16, String str2, byte[][] bArr);

        void onStateChange(String str, long j16, int i16);
    }

    private native void destoryBindingWcwss(long j16);

    private native void doOnRunningStateWcwss(String str, long j16);

    private native long initBindingWcwss(long j16, long j17, long j18);

    private native int initCallBack(long j16, IWcWssWebSocketListener iWcWssWebSocketListener, IWcWssReportListener iWcWssReportListener);

    private native void initConfigWcwss(String str, long j16, HashMap<String, String> map);

    private native void initConfigWhiteBlackList(String str, long j16, ArrayList<String> arrayList, ArrayList<String> arrayList2);

    private native void testBindingWcwss(long j16);

    private native void updateNativeInterface(String str, long j16, long j17, int i16);

    public void destoryWcwss() {
        if (this.mNativeInst != -1 && this.initCallBackFlag) {
            this.initCallBackFlag = false;
            destoryBindingWcwss(this.mNativeInst);
            this.mNativeInst = -1L;
        }
    }

    public void doOnRunningState() {
        doOnRunningStateWcwss(this.mStrNativeInst, this.mNativeInst);
    }

    public void initConfig(HashMap<String, String> map) {
        initConfigWcwss(this.mStrNativeInst, this.mNativeInst, map);
    }

    public void initConfigWhiteBlack(ArrayList<String> arrayList, ArrayList<String> arrayList2) {
        initConfigWhiteBlackList(this.mStrNativeInst, this.mNativeInst, arrayList, arrayList2);
    }

    public String initWcwss(long j16, long j17, long j18) {
        this.mNativeInst = initBindingWcwss(j16, j17, j18);
        this.mStrNativeInst = String.valueOf(this.mNativeInst);
        return this.mStrNativeInst;
    }

    public int setCallback(IWcWssWebSocketListener iWcWssWebSocketListener, IWcWssReportListener iWcWssReportListener) {
        if (this.mNativeInst == -1) {
            return NEW_WCWSS_ERROR;
        }
        if (this.initCallBackFlag) {
            return REPEAT_INIT_ERROR;
        }
        int iInitCallBack = initCallBack(this.mNativeInst, iWcWssWebSocketListener, iWcWssReportListener);
        if (iInitCallBack != 0) {
            return INIT_ERROR;
        }
        this.initCallBackFlag = true;
        return iInitCallBack;
    }

    public void testBindWcwss(String str) {
        testBindingWcwss(Long.parseLong(str));
    }

    public void updateInterface(long j16, int i16) {
        updateNativeInterface(this.mStrNativeInst, this.mNativeInst, j16, i16);
    }
}
