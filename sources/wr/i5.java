package wr;

import com.tencent.mm.autogen.events.SendAppMsgEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum i5 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f416595d = null;

    i5() {
    }

    @Override // zq.q
    public Object get() {
        Object g5Var = this.f416595d;
        if (g5Var == null) {
            synchronized (this) {
                g5Var = this.f416595d;
                if (g5Var == null) {
                    g5Var = new g5();
                    this.f416595d = g5Var;
                }
            }
        }
        return (g5) g5Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return h5.f416589a;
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
        return Objects.equals(obj, SendAppMsgEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(g5.class.getName());
    }
}
