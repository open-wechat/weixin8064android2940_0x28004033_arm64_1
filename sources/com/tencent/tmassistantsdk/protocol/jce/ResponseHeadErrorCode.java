package com.tencent.tmassistantsdk.protocol.jce;

import java.io.Serializable;

/* loaded from: classes6.dex */
public final class ResponseHeadErrorCode implements Serializable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final int _EC_BUSINESS_ERROR = -11;
    public static final int _EC_SERVER_INTERNAL_ERROR = -10;
    private String __T;
    private int __value;
    private static ResponseHeadErrorCode[] __values = new ResponseHeadErrorCode[2];
    public static final ResponseHeadErrorCode EC_SERVER_INTERNAL_ERROR = new ResponseHeadErrorCode(0, -10, "EC_SERVER_INTERNAL_ERROR");
    public static final ResponseHeadErrorCode EC_BUSINESS_ERROR = new ResponseHeadErrorCode(1, -11, "EC_BUSINESS_ERROR");

    private ResponseHeadErrorCode(int i16, int i17, String str) {
        new String();
        this.__T = str;
        this.__value = i17;
        __values[i16] = this;
    }

    public static ResponseHeadErrorCode convert(int i16) {
        int i17 = 0;
        while (true) {
            ResponseHeadErrorCode[] responseHeadErrorCodeArr = __values;
            if (i17 >= responseHeadErrorCodeArr.length) {
                return null;
            }
            if (responseHeadErrorCodeArr[i17].value() == i16) {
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

    public static ResponseHeadErrorCode convert(String str) {
        int i16 = 0;
        while (true) {
            ResponseHeadErrorCode[] responseHeadErrorCodeArr = __values;
            if (i16 >= responseHeadErrorCodeArr.length) {
                return null;
            }
            if (responseHeadErrorCodeArr[i16].toString().equals(str)) {
                return __values[i16];
            }
            i16++;
        }
    }
}
