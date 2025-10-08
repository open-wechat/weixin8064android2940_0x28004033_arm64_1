package com.tencent.mm.plugin.zero;

import com.tencent.mm.app.o5;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes5.dex */
public enum LoadNormsgJNIServiceProvider implements zq.q {
    INSTANCE;

    private volatile Object mInstance = null;

    public static final class LazyCache_onProcess {
        static final List<Object> value = Arrays.asList(o5.MATCH_MM, o5.MATCH_PUSH, o5.MATCH_TOOLS, o5.MATCH_APPBRAND, o5.MATCH_MAGIC_EMOJI, o5.MATCH_EXDEVICE);

        private LazyCache_onProcess() {
        }
    }

    LoadNormsgJNIServiceProvider() {
    }

    private LoadNormsgJNIService create() {
        return new LoadNormsgJNIService();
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
        return "provider ".concat(LoadNormsgJNIService.class.getName());
    }

    @Override // zq.q
    public LoadNormsgJNIService get() {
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
        return (LoadNormsgJNIService) objCreate;
    }
}
