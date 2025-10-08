package com.tencent.mm.plugin.luckymoney.model;

import com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum u3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f136924d = null;

    u3() {
    }

    @Override // zq.q
    public Object get() {
        Object t3Var = this.f136924d;
        if (t3Var == null) {
            synchronized (this) {
                t3Var = this.f136924d;
                if (t3Var == null) {
                    t3Var = new t3();
                    this.f136924d = t3Var;
                }
            }
        }
        return (t3) t3Var;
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
        return Objects.equals(obj, CheckResUpdateCacheFileEvent.class) || Objects.equals(obj, 721);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(t3.class.getName());
    }
}
