package com.tencent.mm.plugin.appbrand.report;

/* loaded from: classes5.dex */
public enum m implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f82825d = null;

    m() {
    }

    @Override // zq.q
    public Object get() {
        Object jVar = this.f82825d;
        if (jVar == null) {
            synchronized (this) {
                jVar = this.f82825d;
                if (jVar == null) {
                    jVar = new j();
                    this.f82825d = jVar;
                }
            }
        }
        return (j) jVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return k.f82814a;
            case "onProcess":
                return l.f82821a;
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
        return "provider ".concat(j.class.getName());
    }
}
