package com.tencent.mars.smc;

import wv4.j;
import zq.q;

/* loaded from: classes.dex */
public enum UDRKVCommReportFeatureServiceProvider implements q {
    INSTANCE;

    private volatile Object mInstance = null;

    UDRKVCommReportFeatureServiceProvider() {
    }

    private UDRKVCommReportFeatureService create() {
        return new UDRKVCommReportFeatureService();
    }

    public String getExtensionQualifierClassName() {
        return j.class.getName();
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        if (str.equals("creator")) {
            return Void.class;
        }
        return null;
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return true;
    }

    public void reset() {
        if (this.mInstance != null) {
            synchronized (this) {
                if (this.mInstance != null) {
                    this.mInstance = null;
                }
            }
        }
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(UDRKVCommReportFeatureService.class.getName());
    }

    @Override // zq.q
    public UDRKVCommReportFeatureService get() {
        Object objCreate = this.mInstance;
        if (objCreate == null) {
            synchronized (this) {
                objCreate = this.mInstance;
                if (objCreate == null) {
                    objCreate = create();
                    this.mInstance = objCreate;
                }
            }
        }
        return (UDRKVCommReportFeatureService) objCreate;
    }
}
