package na0;

import java.util.Collections;

/* loaded from: classes.dex */
public enum u implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f309513d = null;

    u() {
    }

    @Override // zq.q
    public Object get() {
        Object tVar = this.f309513d;
        if (tVar == null) {
            synchronized (this) {
                tVar = this.f309513d;
                if (tVar == null) {
                    tVar = new t();
                    this.f309513d = tVar;
                }
            }
        }
        return (t) tVar;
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
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return true;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(t.class.getName());
    }
}
