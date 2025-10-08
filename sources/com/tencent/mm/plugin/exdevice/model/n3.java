package com.tencent.mm.plugin.exdevice.model;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum n3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f93459d = null;

    n3() {
    }

    @Override // zq.q
    public Object get() {
        Object l3Var = this.f93459d;
        if (l3Var == null) {
            synchronized (this) {
                l3Var = this.f93459d;
                if (l3Var == null) {
                    l3Var = new l3();
                    this.f93459d = l3Var;
                }
            }
        }
        return (l3) l3Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return m3.f93450a;
            case "creator":
                return Void.class;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, cv4.a.ON_SPLASH);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(l3.class.getName());
    }
}
