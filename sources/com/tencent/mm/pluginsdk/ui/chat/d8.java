package com.tencent.mm.pluginsdk.ui.chat;

import java.util.Collections;

/* loaded from: classes.dex */
public enum d8 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f179976d = null;

    d8() {
    }

    @Override // zq.q
    public Object get() {
        Object c8Var = this.f179976d;
        if (c8Var == null) {
            synchronized (this) {
                c8Var = this.f179976d;
                if (c8Var == null) {
                    c8Var = new c8();
                    this.f179976d = c8Var;
                }
            }
        }
        return (c8) c8Var;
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
        return "provider ".concat(c8.class.getName());
    }
}
