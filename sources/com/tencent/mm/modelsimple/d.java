package com.tencent.mm.modelsimple;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum d implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f67162d = null;

    d() {
    }

    @Override // zq.q
    public Object get() {
        Object cVar = this.f67162d;
        if (cVar == null) {
            synchronized (this) {
                cVar = this.f67162d;
                if (cVar == null) {
                    cVar = new c();
                    this.f67162d = cVar;
                }
            }
        }
        return (c) cVar;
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
        return "provider ".concat(c.class.getName());
    }
}
