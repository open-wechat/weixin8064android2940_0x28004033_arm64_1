package cq2;

import com.tencent.mm.autogen.events.ReleaseFingerPrintAuthEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum l1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f205335d = null;

    l1() {
    }

    @Override // zq.q
    public Object get() {
        Object j1Var = this.f205335d;
        if (j1Var == null) {
            synchronized (this) {
                j1Var = this.f205335d;
                if (j1Var == null) {
                    j1Var = new j1();
                    this.f205335d = j1Var;
                }
            }
        }
        return (j1) j1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return k1.f205327a;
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
        return Objects.equals(obj, ReleaseFingerPrintAuthEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(j1.class.getName());
    }
}
