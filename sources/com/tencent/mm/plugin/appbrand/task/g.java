package com.tencent.mm.plugin.appbrand.task;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum g implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f83826d = null;

    g() {
    }

    @Override // zq.q
    public Object get() {
        Object eVar = this.f83826d;
        if (eVar == null) {
            synchronized (this) {
                eVar = this.f83826d;
                if (eVar == null) {
                    eVar = new e();
                    this.f83826d = eVar;
                }
            }
        }
        return (e) eVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return f.f83823a;
            case "creator":
                return Void.class;
            default:
                return null;
        }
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
        return "provider ".concat(e.class.getName());
    }
}
