package com.tencent.mm.feature.emoji;

import java.util.Collections;

/* loaded from: classes.dex */
public enum xa implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f62718d = null;

    xa() {
    }

    @Override // zq.q
    public Object get() {
        Object waVar = this.f62718d;
        if (waVar == null) {
            synchronized (this) {
                waVar = this.f62718d;
                if (waVar == null) {
                    waVar = new wa();
                    this.f62718d = waVar;
                }
            }
        }
        return (wa) waVar;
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
        return "provider ".concat(wa.class.getName());
    }
}
