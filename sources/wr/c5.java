package wr;

import com.tencent.mm.autogen.events.SDKOpenOfflinePayEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum c5 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f416553d = null;

    c5() {
    }

    @Override // zq.q
    public Object get() {
        Object a5Var = this.f416553d;
        if (a5Var == null) {
            synchronized (this) {
                a5Var = this.f416553d;
                if (a5Var == null) {
                    a5Var = new a5();
                    this.f416553d = a5Var;
                }
            }
        }
        return (a5) a5Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return b5.f416547a;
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
        return Objects.equals(obj, SDKOpenOfflinePayEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(a5.class.getName());
    }
}
