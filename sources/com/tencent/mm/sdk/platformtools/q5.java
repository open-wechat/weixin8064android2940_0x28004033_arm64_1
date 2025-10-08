package com.tencent.mm.sdk.platformtools;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum q5 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f182449d = null;

    q5() {
    }

    @Override // zq.q
    public Object get() {
        Object p5Var = this.f182449d;
        if (p5Var == null) {
            synchronized (this) {
                p5Var = this.f182449d;
                if (p5Var == null) {
                    p5Var = new p5();
                    this.f182449d = p5Var;
                }
            }
        }
        return (p5) p5Var;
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
        return "provider ".concat(p5.class.getName());
    }
}
