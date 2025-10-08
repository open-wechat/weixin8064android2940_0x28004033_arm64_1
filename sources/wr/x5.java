package wr;

import com.tencent.mm.autogen.events.SwitchAccountKillProcessEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum x5 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f416703d = null;

    x5() {
    }

    @Override // zq.q
    public Object get() {
        Object v5Var = this.f416703d;
        if (v5Var == null) {
            synchronized (this) {
                v5Var = this.f416703d;
                if (v5Var == null) {
                    v5Var = new v5();
                    this.f416703d = v5Var;
                }
            }
        }
        return (v5) v5Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return w5.f416691a;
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
        return Objects.equals(obj, SwitchAccountKillProcessEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(v5.class.getName());
    }
}
