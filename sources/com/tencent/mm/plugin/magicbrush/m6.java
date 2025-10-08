package com.tencent.mm.plugin.magicbrush;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum m6 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f139332d = null;

    m6() {
    }

    @Override // zq.q
    public Object get() {
        Object l6Var = this.f139332d;
        if (l6Var == null) {
            synchronized (this) {
                l6Var = this.f139332d;
                if (l6Var == null) {
                    l6Var = new l6();
                    this.f139332d = l6Var;
                }
            }
        }
        return (l6) l6Var;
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
        return "provider ".concat(l6.class.getName());
    }
}
