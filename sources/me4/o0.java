package me4;

import com.tencent.mm.autogen.events.GetFTFNecessaryElementsEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum o0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f304585d = null;

    o0() {
    }

    @Override // zq.q
    public Object get() {
        Object m0Var = this.f304585d;
        if (m0Var == null) {
            synchronized (this) {
                m0Var = this.f304585d;
                if (m0Var == null) {
                    m0Var = new m0();
                    this.f304585d = m0Var;
                }
            }
        }
        return (m0) m0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return n0.f304582a;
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
        return Objects.equals(obj, GetFTFNecessaryElementsEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(m0.class.getName());
    }
}
