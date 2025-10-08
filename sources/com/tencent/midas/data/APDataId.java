package com.tencent.midas.data;

/* loaded from: classes15.dex */
public class APDataId {
    private static APDataId gInstance;
    private static int paydataCount;
    private final String TENCENTUNIPAY_DATAID_FLAG = APPluginDataInterface.SHARE_PREFERENCE_NAME;
    private final String DATA_DISCOUNT_INIT = "initdataCount";
    private final String DATA_DISCOUNT_PAY = "dataCount";

    private APDataId() {
    }

    public static int getDataId() {
        int i16 = paydataCount;
        paydataCount = i16 + 1;
        return i16;
    }

    public static void initDataId() {
        paydataCount = 0;
    }
}
