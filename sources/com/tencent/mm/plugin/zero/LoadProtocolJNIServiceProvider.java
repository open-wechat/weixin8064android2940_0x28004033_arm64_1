package com.tencent.mm.plugin.zero;

import com.tencent.mm.app.o5;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* loaded from: classes6.dex */
public enum LoadProtocolJNIServiceProvider implements zq.q {
    INSTANCE;

    private volatile Object mInstance = null;

    /* loaded from: classes5.dex */
    public static final class LazyCache_dependencies {
        static final List<Object> value = Arrays.asList(LoadNormsgJNIService.class, s0.class);

        private LazyCache_dependencies() {
        }
    }

    public static final class LazyCache_onProcess {
        static final List<Object> value = Arrays.asList(o5.MATCH_MM, o5.MATCH_PUSH);

        private LazyCache_onProcess() {
        }
    }

    LoadProtocolJNIServiceProvider() {
    }

    private LoadProtocolJNIService create() {
        return new LoadProtocolJNIService();
    }

    public String getExtensionQualifierClassName() {
        return cv4.b.class.getName();
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return LazyCache_dependencies.value;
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
        return Objects.equals(obj, cv4.a.ON_SPLASH);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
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
        return "provider ".concat(LoadProtocolJNIService.class.getName());
    }

    @Override // zq.q
    public LoadProtocolJNIService get() {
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
        return (LoadProtocolJNIService) objCreate;
    }
}
