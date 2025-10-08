package qv1;

import com.tencent.mm.autogen.events.ExDeviceUploadXlogEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum h0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f340446d = null;

    h0() {
    }

    @Override // zq.q
    public Object get() {
        Object g0Var = this.f340446d;
        if (g0Var == null) {
            synchronized (this) {
                g0Var = this.f340446d;
                if (g0Var == null) {
                    g0Var = new g0();
                    this.f340446d = g0Var;
                }
            }
        }
        return (g0) g0Var;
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
        return Objects.equals(obj, ExDeviceUploadXlogEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(g0.class.getName());
    }
}
