package me4;

import com.tencent.mm.autogen.events.WCPayWalletBufferEvent;
import java.util.Objects;

/* loaded from: classes.dex */
public enum t0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f304598d = null;

    t0() {
    }

    @Override // zq.q
    public Object get() {
        Object r0Var = this.f304598d;
        if (r0Var == null) {
            synchronized (this) {
                r0Var = this.f304598d;
                if (r0Var == null) {
                    r0Var = new r0();
                    this.f304598d = r0Var;
                }
            }
        }
        return (r0) r0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return s0.f304594a;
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
        return Objects.equals(obj, WCPayWalletBufferEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(r0.class.getName());
    }
}
