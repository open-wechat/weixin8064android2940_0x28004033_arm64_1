package uz2;

import com.tencent.mm.autogen.events.HomeUITabChangeEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum w0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f377105d = null;

    w0() {
    }

    @Override // zq.q
    public Object get() {
        Object v0Var = this.f377105d;
        if (v0Var == null) {
            synchronized (this) {
                v0Var = this.f377105d;
                if (v0Var == null) {
                    v0Var = new v0();
                    this.f377105d = v0Var;
                }
            }
        }
        return (v0) v0Var;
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
        return Objects.equals(obj, HomeUITabChangeEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(v0.class.getName());
    }
}
