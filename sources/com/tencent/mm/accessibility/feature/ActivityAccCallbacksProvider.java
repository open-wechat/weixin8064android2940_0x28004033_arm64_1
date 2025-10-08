package com.tencent.mm.accessibility.feature;

import av4.a;
import java.util.Collections;
import zq.q;

/* loaded from: classes15.dex */
public enum ActivityAccCallbacksProvider implements q {
    INSTANCE;

    private volatile Object mInstance = null;

    ActivityAccCallbacksProvider() {
    }

    private ActivityAccCallbacks create() {
        return new ActivityAccCallbacks();
    }

    public String getExtensionQualifierClassName() {
        return a.class.getName();
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return Collections.EMPTY_LIST;
            case "creator":
                return Void.class;
            case "accountAware":
                return Boolean.FALSE;
            default:
                return null;
        }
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
        return "provider ".concat(ActivityAccCallbacks.class.getName());
    }

    @Override // zq.q
    public ActivityAccCallbacks get() {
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
        return (ActivityAccCallbacks) objCreate;
    }
}
