package p20;

import com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent;
import java.util.Objects;

/* loaded from: classes.dex */
public enum d0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f323721d = null;

    d0() {
    }

    @Override // zq.q
    public Object get() {
        Object b0Var = this.f323721d;
        if (b0Var == null) {
            synchronized (this) {
                b0Var = this.f323721d;
                if (b0Var == null) {
                    b0Var = new b0();
                    this.f323721d = b0Var;
                }
            }
        }
        return (b0) b0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return c0.f323716a;
            case "creator":
                return Void.class;
            case "accountAware":
                return Boolean.TRUE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, CheckResUpdateCacheFileEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(b0.class.getName());
    }
}
