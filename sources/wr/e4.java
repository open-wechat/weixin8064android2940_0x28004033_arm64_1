package wr;

import com.tencent.mm.autogen.events.Launch3RdAppEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum e4 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f416564d = null;

    e4() {
    }

    @Override // zq.q
    public Object get() {
        Object c4Var = this.f416564d;
        if (c4Var == null) {
            synchronized (this) {
                c4Var = this.f416564d;
                if (c4Var == null) {
                    c4Var = new c4();
                    this.f416564d = c4Var;
                }
            }
        }
        return (c4) c4Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return d4.f416560a;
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
        return Objects.equals(obj, Launch3RdAppEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(c4.class.getName());
    }
}
