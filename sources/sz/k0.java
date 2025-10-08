package sz;

import com.tencent.mm.autogen.events.WeChatFrontBackEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum k0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f359669d = null;

    k0() {
    }

    @Override // zq.q
    public Object get() {
        Object i0Var = this.f359669d;
        if (i0Var == null) {
            synchronized (this) {
                i0Var = this.f359669d;
                if (i0Var == null) {
                    i0Var = new i0();
                    this.f359669d = i0Var;
                }
            }
        }
        return (i0) i0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return j0.f359666a;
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
        return Objects.equals(obj, WeChatFrontBackEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(i0.class.getName());
    }
}
