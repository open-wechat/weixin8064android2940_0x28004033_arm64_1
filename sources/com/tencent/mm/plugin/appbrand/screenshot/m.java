package com.tencent.mm.plugin.appbrand.screenshot;

/* loaded from: classes5.dex */
public enum m implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f83392d = null;

    m() {
    }

    @Override // zq.q
    public Object get() {
        Object jVar = this.f83392d;
        if (jVar == null) {
            synchronized (this) {
                jVar = this.f83392d;
                if (jVar == null) {
                    jVar = new j();
                    this.f83392d = jVar;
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
                return k.f83388a;
            case "onProcess":
                return l.f83389a;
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
