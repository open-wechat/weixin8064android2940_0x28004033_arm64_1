package wr;

import com.tencent.mm.autogen.events.ResendMsgEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum q4 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f416648d = null;

    q4() {
    }

    @Override // zq.q
    public Object get() {
        Object o4Var = this.f416648d;
        if (o4Var == null) {
            synchronized (this) {
                o4Var = this.f416648d;
                if (o4Var == null) {
                    o4Var = new o4();
                    this.f416648d = o4Var;
                }
            }
        }
        return (o4) o4Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return p4.f416644a;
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
        return Objects.equals(obj, ResendMsgEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(o4.class.getName());
    }
}
