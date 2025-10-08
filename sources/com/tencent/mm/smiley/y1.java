package com.tencent.mm.smiley;

import java.util.Collections;

/* loaded from: classes.dex */
public enum y1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f182931d = null;

    y1() {
    }

    @Override // zq.q
    public Object get() {
        Object objGa = this.f182931d;
        if (objGa == null) {
            synchronized (this) {
                objGa = this.f182931d;
                if (objGa == null) {
                    objGa = w1.ga();
                    this.f182931d = objGa;
                }
            }
        }
        return (w1) objGa;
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
        return "provider ".concat(w1.class.getName());
    }
}
