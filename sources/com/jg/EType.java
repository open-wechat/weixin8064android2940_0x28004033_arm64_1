package com.jg;

/* loaded from: classes9.dex */
public enum EType {
    ALL,
    ACTIVITYCHECK,
    PROVIDERCHECK,
    RECEIVERCHECK,
    SERVICESCHECK,
    PERMISSIONCHECK,
    INTENTCHECK,
    SECURERANDOMCHECK,
    JSEXECUTECHECK,
    HTTPSCHECK;

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static EType[] valuesCustom() {
        EType[] eTypeArrValuesCustom = values();
        int length = eTypeArrValuesCustom.length;
        EType[] eTypeArr = new EType[length];
        System.arraycopy(eTypeArrValuesCustom, 0, eTypeArr, 0, length);
        return eTypeArr;
    }
}
