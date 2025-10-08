package com.tencent.mm.ui.tools;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum nb implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f197307d = null;

    nb() {
    }

    @Override // zq.q
    public Object get() {
        Object mbVar = this.f197307d;
        if (mbVar == null) {
            synchronized (this) {
                mbVar = this.f197307d;
                if (mbVar == null) {
                    mbVar = new mb();
                    this.f197307d = mbVar;
                }
            }
        }
        return (mb) mbVar;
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
        return Objects.equals(obj, 302) || Objects.equals(obj, 138);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(mb.class.getName());
    }
}
