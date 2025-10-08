package wr;

import com.tencent.mm.autogen.events.OnAuthSyncEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum n4 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f416630d = null;

    n4() {
    }

    @Override // zq.q
    public Object get() {
        Object l4Var = this.f416630d;
        if (l4Var == null) {
            synchronized (this) {
                l4Var = this.f416630d;
                if (l4Var == null) {
                    l4Var = new l4();
                    this.f416630d = l4Var;
                }
            }
        }
        return (l4) l4Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return m4.f416620a;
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
        return Objects.equals(obj, OnAuthSyncEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(l4.class.getName());
    }
}
