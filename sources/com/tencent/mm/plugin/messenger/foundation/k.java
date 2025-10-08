package com.tencent.mm.plugin.messenger.foundation;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum k implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f139892d = null;

    k() {
    }

    @Override // zq.q
    public Object get() {
        Object jVar = this.f139892d;
        if (jVar == null) {
            synchronized (this) {
                jVar = this.f139892d;
                if (jVar == null) {
                    jVar = new j();
                    this.f139892d = jVar;
                }
            }
        }
        return (j) jVar;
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
        return Objects.equals(obj, 30) || Objects.equals(obj, Integer.valueOf(p61.h.CTRL_INDEX));
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(j.class.getName());
    }
}
