package qw4;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum l implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f340754d = null;

    l() {
    }

    @Override // zq.q
    public Object get() {
        Object jVar = this.f340754d;
        if (jVar == null) {
            synchronized (this) {
                jVar = this.f340754d;
                if (jVar == null) {
                    jVar = new j();
                    this.f340754d = jVar;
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
                return Collections.EMPTY_LIST;
            case "onProcess":
                return k.f340750a;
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
