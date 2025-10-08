package mi1;

import com.tencent.mm.autogen.events.OnActivityNewIntentEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum h1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f305393d = null;

    h1() {
    }

    @Override // zq.q
    public Object get() {
        Object g1Var = this.f305393d;
        if (g1Var == null) {
            synchronized (this) {
                g1Var = this.f305393d;
                if (g1Var == null) {
                    g1Var = new g1();
                    this.f305393d = g1Var;
                }
            }
        }
        return (g1) g1Var;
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
        return Objects.equals(obj, OnActivityNewIntentEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(g1.class.getName());
    }
}
