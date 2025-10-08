package com.tencent.mm.plugin.appbrand.jsapi.media;

import java.util.Collections;

/* loaded from: classes.dex */
public enum e7 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f76948d = null;

    e7() {
    }

    @Override // zq.q
    public Object get() {
        Object d7Var = this.f76948d;
        if (d7Var == null) {
            synchronized (this) {
                d7Var = this.f76948d;
                if (d7Var == null) {
                    d7Var = new d7();
                    this.f76948d = d7Var;
                }
            }
        }
        return (d7) d7Var;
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
        return "provider ".concat(d7.class.getName());
    }
}
