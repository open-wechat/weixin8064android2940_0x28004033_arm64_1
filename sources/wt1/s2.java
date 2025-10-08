package wt1;

import com.tencent.mm.autogen.events.GifErrorCodeEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum s2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f417133d = null;

    s2() {
    }

    @Override // zq.q
    public Object get() {
        Object q2Var = this.f417133d;
        if (q2Var == null) {
            synchronized (this) {
                q2Var = this.f417133d;
                if (q2Var == null) {
                    q2Var = new q2();
                    this.f417133d = q2Var;
                }
            }
        }
        return (q2) q2Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return r2.f417130a;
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
        return Objects.equals(obj, GifErrorCodeEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(q2.class.getName());
    }
}
