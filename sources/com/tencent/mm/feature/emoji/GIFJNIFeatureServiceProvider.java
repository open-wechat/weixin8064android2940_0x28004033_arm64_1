package com.tencent.mm.feature.emoji;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum GIFJNIFeatureServiceProvider implements zq.q {
    INSTANCE;

    private volatile Object mInstance = null;

    GIFJNIFeatureServiceProvider() {
    }

    private GIFJNIFeatureService create() {
        return new GIFJNIFeatureService();
    }

    public String getExtensionQualifierClassName() {
        return cv4.b.class.getName();
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
        }
        return Collections.EMPTY_LIST;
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
        return "provider ".concat(GIFJNIFeatureService.class.getName());
    }

    @Override // zq.q
    public GIFJNIFeatureService get() {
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
        return (GIFJNIFeatureService) objCreate;
    }
}
