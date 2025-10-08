package com.tencent.mm.app;

import com.tencent.mm.autogen.events.MediaLeakEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum s4 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f51170d = null;

    s4() {
    }

    @Override // zq.q
    public Object get() {
        Object q4Var = this.f51170d;
        if (q4Var == null) {
            synchronized (this) {
                q4Var = this.f51170d;
                if (q4Var == null) {
                    q4Var = new q4();
                    this.f51170d = q4Var;
                }
            }
        }
        return (q4) q4Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return r4.f51152a;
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
        return Objects.equals(obj, MediaLeakEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(q4.class.getName());
    }
}
