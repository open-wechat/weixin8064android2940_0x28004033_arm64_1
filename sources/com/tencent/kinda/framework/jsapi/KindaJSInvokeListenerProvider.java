package com.tencent.kinda.framework.jsapi;

import av4.a;
import com.tencent.mm.app.o5;
import com.tencent.mm.autogen.events.KindaJSInvokeEvent;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import zq.q;

/* loaded from: classes6.dex */
public enum KindaJSInvokeListenerProvider implements q {
    INSTANCE;

    private volatile Object mInstance = null;

    public static final class LazyCache_onProcess {
        static final List<Object> value = Arrays.asList(o5.MATCH_MM);

        private LazyCache_onProcess() {
        }
    }

    KindaJSInvokeListenerProvider() {
    }

    private KindaJSInvokeListener create() {
        return new KindaJSInvokeListener();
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
        return Objects.equals(obj, KindaJSInvokeEvent.class);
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
        return "provider ".concat(KindaJSInvokeListener.class.getName());
    }

    @Override // zq.q
    public KindaJSInvokeListener get() {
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
        return (KindaJSInvokeListener) objCreate;
    }
}
