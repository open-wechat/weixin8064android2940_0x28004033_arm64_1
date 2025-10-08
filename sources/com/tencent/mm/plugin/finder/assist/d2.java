package com.tencent.mm.plugin.finder.assist;

import com.tencent.mm.autogen.events.FinderCreateAccountResultEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum d2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f96606d = null;

    d2() {
    }

    @Override // zq.q
    public Object get() {
        Object c2Var = this.f96606d;
        if (c2Var == null) {
            synchronized (this) {
                c2Var = this.f96606d;
                if (c2Var == null) {
                    c2Var = new c2();
                    this.f96606d = c2Var;
                }
            }
        }
        return (c2) c2Var;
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
        return Objects.equals(obj, FinderCreateAccountResultEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(c2.class.getName());
    }
}
