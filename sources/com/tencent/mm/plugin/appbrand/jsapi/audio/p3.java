package com.tencent.mm.plugin.appbrand.jsapi.audio;

import java.util.Collections;

/* loaded from: classes.dex */
public enum p3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f74807d = null;

    p3() {
    }

    @Override // zq.q
    public Object get() {
        Object o3Var = this.f74807d;
        if (o3Var == null) {
            synchronized (this) {
                o3Var = this.f74807d;
                if (o3Var == null) {
                    o3Var = new o3();
                    this.f74807d = o3Var;
                }
            }
        }
        return (o3) o3Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
        }
        return Collections.EMPTY_LIST;
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return true;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(o3.class.getName());
    }
}
