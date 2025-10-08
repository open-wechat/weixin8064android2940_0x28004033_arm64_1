package com.tencent.mm.plugin.appbrand.task;

import com.tencent.mm.autogen.events.FontSizeChangedEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum v1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f83995d = null;

    v1() {
    }

    @Override // zq.q
    public Object get() {
        Object t1Var = this.f83995d;
        if (t1Var == null) {
            synchronized (this) {
                t1Var = this.f83995d;
                if (t1Var == null) {
                    t1Var = new t1();
                    this.f83995d = t1Var;
                }
            }
        }
        return (t1) t1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return u1.f83986a;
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
        return Objects.equals(obj, FontSizeChangedEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(t1.class.getName());
    }
}
