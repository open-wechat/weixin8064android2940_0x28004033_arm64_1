package com.tencent.mm.feature.finder.live;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum d implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f62791d = null;

    d() {
    }

    @Override // zq.q
    public Object get() {
        Object cVar = this.f62791d;
        if (cVar == null) {
            synchronized (this) {
                cVar = this.f62791d;
                if (cVar == null) {
                    cVar = new c();
                    this.f62791d = cVar;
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
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return true;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(c.class.getName());
    }
}
