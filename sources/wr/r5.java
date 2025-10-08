package wr;

import com.tencent.mm.autogen.events.ShowPhoneMenuEvent;
import java.util.Objects;

/* loaded from: classes.dex */
public enum r5 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f416661d = null;

    r5() {
    }

    @Override // zq.q
    public Object get() {
        Object p5Var = this.f416661d;
        if (p5Var == null) {
            synchronized (this) {
                p5Var = this.f416661d;
                if (p5Var == null) {
                    p5Var = new p5();
                    this.f416661d = p5Var;
                }
            }
        }
        return (p5) p5Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return q5.f416649a;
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
        return Objects.equals(obj, ShowPhoneMenuEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(p5.class.getName());
    }
}
