package com.tencent.mm.plugin.webview.model;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum r4 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f173027d = null;

    r4() {
    }

    @Override // zq.q
    public Object get() {
        Object q4Var = this.f173027d;
        if (q4Var == null) {
            synchronized (this) {
                q4Var = this.f173027d;
                if (q4Var == null) {
                    q4Var = new q4();
                    this.f173027d = q4Var;
                }
            }
        }
        return (q4) q4Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return Collections.EMPTY_LIST;
            case "creator":
                return Void.class;
            case "accountAware":
                return Boolean.FALSE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, 4);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(q4.class.getName());
    }
}
