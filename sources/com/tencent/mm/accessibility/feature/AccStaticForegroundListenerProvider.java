package com.tencent.mm.accessibility.feature;

import av4.a;
import com.tencent.mm.app.o5;
import java.util.Arrays;
import java.util.List;
import zq.q;

/* loaded from: classes5.dex */
public enum AccStaticForegroundListenerProvider implements q {
    INSTANCE;

    private volatile Object mInstance = null;

    public static final class LazyCache_onProcess {
        static final List<Object> value = Arrays.asList(o5.MATCH_MM, o5.MATCH_TOOLS, o5.MATCH_APPBRAND, o5.MATCH_SUPPORT, o5.MATCH_SWITCH, o5.MATCH_NOSPACE);

        private LazyCache_onProcess() {
        }
    }

    AccStaticForegroundListenerProvider() {
    }

    private AccStaticForegroundListener create() {
        return new AccStaticForegroundListener();
    }

    public String getExtensionQualifierClassName() {
        return a.class.getName();
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return LazyCache_onProcess.value;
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
        return "provider ".concat(AccStaticForegroundListener.class.getName());
    }

    @Override // zq.q
    public AccStaticForegroundListener get() {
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
        return (AccStaticForegroundListener) objCreate;
    }
}
