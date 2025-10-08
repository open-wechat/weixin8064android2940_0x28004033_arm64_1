package com.tencent.mm.plugin.appbrand;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum xf implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f86890d = null;

    xf() {
    }

    @Override // zq.q
    public Object get() {
        Object wfVar = this.f86890d;
        if (wfVar == null) {
            synchronized (this) {
                wfVar = this.f86890d;
                if (wfVar == null) {
                    wfVar = new wf();
                    this.f86890d = wfVar;
                }
            }
        }
        return (wf) wfVar;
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
        return Objects.equals(obj, 3);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(wf.class.getName());
    }
}
