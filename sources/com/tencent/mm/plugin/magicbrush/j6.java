package com.tencent.mm.plugin.magicbrush;

import java.util.Collections;

/* loaded from: classes.dex */
public enum j6 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f139302d = null;

    j6() {
    }

    @Override // zq.q
    public Object get() {
        Object i6Var = this.f139302d;
        if (i6Var == null) {
            synchronized (this) {
                i6Var = this.f139302d;
                if (i6Var == null) {
                    i6Var = new i6();
                    this.f139302d = i6Var;
                }
            }
        }
        return (i6) i6Var;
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
        return "provider ".concat(i6.class.getName());
    }
}
