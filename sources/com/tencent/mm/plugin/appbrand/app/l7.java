package com.tencent.mm.plugin.appbrand.app;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum l7 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f70829d = null;

    l7() {
    }

    @Override // zq.q
    public Object get() {
        Object k7Var = this.f70829d;
        if (k7Var == null) {
            synchronized (this) {
                k7Var = this.f70829d;
                if (k7Var == null) {
                    k7Var = new k7();
                    this.f70829d = k7Var;
                }
            }
        }
        return (k7) k7Var;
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
        return "provider ".concat(k7.class.getName());
    }
}
