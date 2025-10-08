package com.tencent.mm.plugin.webview.modeltools;

import java.util.Collections;

/* loaded from: classes.dex */
public enum b0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f173189d = null;

    b0() {
    }

    @Override // zq.q
    public Object get() {
        Object zVar = this.f173189d;
        if (zVar == null) {
            synchronized (this) {
                zVar = this.f173189d;
                if (zVar == null) {
                    zVar = new z();
                    this.f173189d = zVar;
                }
            }
        }
        return (z) zVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return a0.f173185a;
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
        return "provider ".concat(z.class.getName());
    }
}
