package com.tencent.mm.feature.emoji;

import java.util.Collections;

/* loaded from: classes.dex */
public enum ta implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f62649d = null;

    ta() {
    }

    @Override // zq.q
    public Object get() {
        Object saVar = this.f62649d;
        if (saVar == null) {
            synchronized (this) {
                saVar = this.f62649d;
                if (saVar == null) {
                    saVar = new sa();
                    this.f62649d = saVar;
                }
            }
        }
        return (sa) saVar;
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
        return "provider ".concat(sa.class.getName());
    }
}
