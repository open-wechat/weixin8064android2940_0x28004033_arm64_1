package com.tencent.kinda.framework;

import com.tencent.mm.app.o5;
import cv4.b;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import zq.q;

/* loaded from: classes5.dex */
public enum OfflinePayTsmServicesProvider implements q {
    INSTANCE;

    private volatile Object mInstance = null;

    public static final class LazyCache_onProcess {
        static final List<Object> value = Arrays.asList(o5.MATCH_MM);

        private LazyCache_onProcess() {
        }
    }

    OfflinePayTsmServicesProvider() {
    }

    private OfflinePayTsmServices create() {
        return new OfflinePayTsmServices();
    }

    public String getExtensionQualifierClassName() {
        return b.class.getName();
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return LazyCache_onProcess.value;
            case "creator":
                return Void.class;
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
        return "provider ".concat(OfflinePayTsmServices.class.getName());
    }

    @Override // zq.q
    public OfflinePayTsmServices get() {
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
        return (OfflinePayTsmServices) objCreate;
    }
}
