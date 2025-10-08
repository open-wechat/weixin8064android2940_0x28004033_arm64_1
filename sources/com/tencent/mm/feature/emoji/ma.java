package com.tencent.mm.feature.emoji;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum ma implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f62534d = null;

    ma() {
    }

    @Override // zq.q
    public Object get() {
        Object laVar = this.f62534d;
        if (laVar == null) {
            synchronized (this) {
                laVar = this.f62534d;
                if (laVar == null) {
                    laVar = new la();
                    this.f62534d = laVar;
                }
            }
        }
        return (la) laVar;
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
        return "provider ".concat(la.class.getName());
    }
}
