package da3;

import com.tencent.mm.autogen.events.MusicPlayerEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum w0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f209537d = null;

    w0() {
    }

    @Override // zq.q
    public Object get() {
        Object o0Var = this.f209537d;
        if (o0Var == null) {
            synchronized (this) {
                o0Var = this.f209537d;
                if (o0Var == null) {
                    o0Var = new o0();
                    this.f209537d = o0Var;
                }
            }
        }
        return (o0) o0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return v0.f209534a;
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
        return Objects.equals(obj, MusicPlayerEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(o0.class.getName());
    }
}
