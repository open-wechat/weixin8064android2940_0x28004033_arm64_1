package wr;

import com.tencent.mm.autogen.events.StartWebViewEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum u5 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f416679d = null;

    u5() {
    }

    @Override // zq.q
    public Object get() {
        Object s5Var = this.f416679d;
        if (s5Var == null) {
            synchronized (this) {
                s5Var = this.f416679d;
                if (s5Var == null) {
                    s5Var = new s5();
                    this.f416679d = s5Var;
                }
            }
        }
        return (s5) s5Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return t5.f416673a;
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
        return Objects.equals(obj, StartWebViewEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(s5.class.getName());
    }
}
