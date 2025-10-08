package com.tencent.mm.plugin.appbrand.app;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes5.dex */
public enum BSPatchJNIWrapperProvider implements zq.q {
    INSTANCE;

    private volatile Object mInstance = null;

    public static final class LazyCache_onProcess {
        static final List<Object> value = Arrays.asList(com.tencent.mm.app.o5.MATCH_MM, com.tencent.mm.app.o5.MATCH_TOOLS, com.tencent.mm.app.o5.MATCH_APPBRAND);

        private LazyCache_onProcess() {
        }
    }

    BSPatchJNIWrapperProvider() {
    }

    private BSPatchJNIWrapper create() {
        return new BSPatchJNIWrapper();
    }

    public String getExtensionQualifierClassName() {
        return cv4.b.class.getName();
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
        return "provider ".concat(BSPatchJNIWrapper.class.getName());
    }

    @Override // zq.q
    public BSPatchJNIWrapper get() {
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
        return (BSPatchJNIWrapper) objCreate;
    }
}
