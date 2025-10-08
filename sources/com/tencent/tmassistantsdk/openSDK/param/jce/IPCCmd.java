package com.tencent.tmassistantsdk.openSDK.param.jce;

import java.io.Serializable;

/* loaded from: classes11.dex */
public final class IPCCmd implements Serializable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final int _BatchDownloadAction = 9;
    public static final int _Empty = 0;
    public static final int _GetDownloadProgress = 3;
    public static final int _GetDownloadState = 2;
    public static final int _OperateDownloadTask = 1;
    public static final int _QueryDownloadTask = 4;
    public static final int _QueryLoginInfo = 6;
    public static final int _QueryLoginState = 7;
    public static final int _ServiceFreeAction = 8;
    public static final int _URIAction = 5;
    private String __T;
    private int __value;
    private static IPCCmd[] __values = new IPCCmd[10];
    public static final IPCCmd Empty = new IPCCmd(0, 0, "Empty");
    public static final IPCCmd OperateDownloadTask = new IPCCmd(1, 1, "OperateDownloadTask");
    public static final IPCCmd GetDownloadState = new IPCCmd(2, 2, "GetDownloadState");
    public static final IPCCmd GetDownloadProgress = new IPCCmd(3, 3, "GetDownloadProgress");
    public static final IPCCmd QueryDownloadTask = new IPCCmd(4, 4, "QueryDownloadTask");
    public static final IPCCmd URIAction = new IPCCmd(5, 5, "URIAction");
    public static final IPCCmd QueryLoginInfo = new IPCCmd(6, 6, "QueryLoginInfo");
    public static final IPCCmd QueryLoginState = new IPCCmd(7, 7, "QueryLoginState");
    public static final IPCCmd ServiceFreeAction = new IPCCmd(8, 8, "ServiceFreeAction");
    public static final IPCCmd BatchDownloadAction = new IPCCmd(9, 9, "BatchDownloadAction");

    private IPCCmd(int i16, int i17, String str) {
        new String();
        this.__T = str;
        this.__value = i17;
        __values[i16] = this;
    }

    public static IPCCmd convert(int i16) {
        int i17 = 0;
        while (true) {
            IPCCmd[] iPCCmdArr = __values;
            if (i17 >= iPCCmdArr.length) {
                return null;
            }
            if (iPCCmdArr[i17].value() == i16) {
                return __values[i17];
            }
            i17++;
        }
    }

    public String toString() {
        return this.__T;
    }

    public int value() {
        return this.__value;
    }

    public static IPCCmd convert(String str) {
        int i16 = 0;
        while (true) {
            IPCCmd[] iPCCmdArr = __values;
            if (i16 >= iPCCmdArr.length) {
                return null;
            }
            if (iPCCmdArr[i16].toString().equals(str)) {
                return __values[i16];
            }
            i16++;
        }
    }
}
