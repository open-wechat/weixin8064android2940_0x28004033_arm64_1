package com.tencent.tmassistantsdk.protocol.jce;

import java.io.Serializable;

/* loaded from: classes6.dex */
public final class JceCmd implements Serializable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final int _Empty = 0;
    public static final int _GetAppSimpleDetail = 5;
    public static final int _GetAppUpdate = 3;
    public static final int _GetSettings = 2;
    public static final int _ReportApkFileInfo = 4;
    public static final int _ReportLog = 1;
    private String __T;
    private int __value;
    private static JceCmd[] __values = new JceCmd[6];
    public static final JceCmd Empty = new JceCmd(0, 0, "Empty");
    public static final JceCmd ReportLog = new JceCmd(1, 1, "ReportLog");
    public static final JceCmd GetSettings = new JceCmd(2, 2, "GetSettings");
    public static final JceCmd GetAppUpdate = new JceCmd(3, 3, "GetAppUpdate");
    public static final JceCmd ReportApkFileInfo = new JceCmd(4, 4, "ReportApkFileInfo");
    public static final JceCmd GetAppSimpleDetail = new JceCmd(5, 5, "GetAppSimpleDetail");

    private JceCmd(int i16, int i17, String str) {
        new String();
        this.__T = str;
        this.__value = i17;
        __values[i16] = this;
    }

    public static JceCmd convert(int i16) {
        int i17 = 0;
        while (true) {
            JceCmd[] jceCmdArr = __values;
            if (i17 >= jceCmdArr.length) {
                return null;
            }
            if (jceCmdArr[i17].value() == i16) {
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

    public static JceCmd convert(String str) {
        int i16 = 0;
        while (true) {
            JceCmd[] jceCmdArr = __values;
            if (i16 >= jceCmdArr.length) {
                return null;
            }
            if (jceCmdArr[i16].toString().equals(str)) {
                return __values[i16];
            }
            i16++;
        }
    }
}
