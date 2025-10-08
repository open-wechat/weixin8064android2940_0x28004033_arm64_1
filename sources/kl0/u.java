package kl0;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum u implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f291296d = null;

    u() {
    }

    @Override // zq.q
    public Object get() {
        Object tVar = this.f291296d;
        if (tVar == null) {
            synchronized (this) {
                tVar = this.f291296d;
                if (tVar == null) {
                    tVar = new t();
                    this.f291296d = tVar;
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
