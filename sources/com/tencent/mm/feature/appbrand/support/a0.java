package com.tencent.mm.feature.appbrand.support;

import java.util.Collections;

/* loaded from: classes.dex */
public enum a0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f61945d = null;

    a0() {
    }

    @Override // zq.q
    public Object get() {
        Object zVar = this.f61945d;
        if (zVar == null) {
            synchronized (this) {
                zVar = this.f61945d;
                if (zVar == null) {
                    zVar = new z();
                    this.f61945d = zVar;
                }
            }
        }
        return (z) zVar;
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
        return "provider ".concat(z.class.getName());
    }
}
