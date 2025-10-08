package id3;

import com.tencent.mm.autogen.events.ResendAllFailNormalMsgEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum c1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f269359d = null;

    c1() {
    }

    @Override // zq.q
    public Object get() {
        Object a1Var = this.f269359d;
        if (a1Var == null) {
            synchronized (this) {
                a1Var = this.f269359d;
                if (a1Var == null) {
                    a1Var = new a1();
                    this.f269359d = a1Var;
                }
            }
        }
        return (a1) a1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return b1.f269353a;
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
        return Objects.equals(obj, ResendAllFailNormalMsgEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(a1.class.getName());
    }
}
