package com.tencent.mm.plugin.multitask;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum l1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f141657d = null;

    l1() {
    }

    @Override // zq.q
    public Object get() {
        Object i1Var = this.f141657d;
        if (i1Var == null) {
            synchronized (this) {
                i1Var = this.f141657d;
                if (i1Var == null) {
                    i1Var = new i1();
                    this.f141657d = i1Var;
                }
            }
        }
        return (i1) i1Var;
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
        return Objects.equals(obj, cv4.a.ASYNC);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(i1.class.getName());
    }
}
