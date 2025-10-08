package com.tencent.mm.legacy.app;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum u implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f64525d = null;

    u() {
    }

    @Override // zq.q
    public Object get() {
        Object tVar = this.f64525d;
        if (tVar == null) {
            synchronized (this) {
                tVar = this.f64525d;
                if (tVar == null) {
                    tVar = new t();
                    this.f64525d = tVar;
                }
            }
        }
        return (t) tVar;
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
        return Objects.equals(obj, cv4.a.ON_SPLASH);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(t.class.getName());
    }
}
