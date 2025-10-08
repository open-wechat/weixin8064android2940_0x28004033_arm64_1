package wr;

import com.tencent.mm.autogen.events.SendMsgEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum l5 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f416619d = null;

    l5() {
    }

    @Override // zq.q
    public Object get() {
        Object j5Var = this.f416619d;
        if (j5Var == null) {
            synchronized (this) {
                j5Var = this.f416619d;
                if (j5Var == null) {
                    j5Var = new j5();
                    this.f416619d = j5Var;
                }
            }
        }
        return (j5) j5Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return k5.f416607a;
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
        return Objects.equals(obj, SendMsgEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(j5.class.getName());
    }
}
