package id3;

import com.tencent.mm.autogen.events.ResendAllFailSnsMsgEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes4.dex */
public enum e1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f269365d = null;

    e1() {
    }

    @Override // zq.q
    public Object get() {
        Object d1Var = this.f269365d;
        if (d1Var == null) {
            synchronized (this) {
                d1Var = this.f269365d;
                if (d1Var == null) {
                    d1Var = new d1();
                    this.f269365d = d1Var;
                }
            }
        }
        return (d1) d1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return Collections.EMPTY_LIST;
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
        return Objects.equals(obj, ResendAllFailSnsMsgEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(d1.class.getName());
    }
}
