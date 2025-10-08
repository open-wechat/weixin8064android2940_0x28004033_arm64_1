package com.tencent.mm.plugin.magicbrush;

import java.util.Collections;

/* loaded from: classes.dex */
public enum z4 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f139453d = null;

    z4() {
    }

    @Override // zq.q
    public Object get() {
        Object y4Var = this.f139453d;
        if (y4Var == null) {
            synchronized (this) {
                y4Var = this.f139453d;
                if (y4Var == null) {
                    y4Var = new y4();
                    this.f139453d = y4Var;
                }
            }
        }
        return (y4) y4Var;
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
        return "provider ".concat(y4.class.getName());
    }
}
