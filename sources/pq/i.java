package pq;

import java.util.Collections;

/* loaded from: classes.dex */
public enum i implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f329754d = null;

    i() {
    }

    @Override // zq.q
    public Object get() {
        Object hVar = this.f329754d;
        if (hVar == null) {
            synchronized (this) {
                hVar = this.f329754d;
                if (hVar == null) {
                    hVar = new h();
                    this.f329754d = hVar;
                }
            }
        }
        return (h) hVar;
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
        return "provider ".concat(h.class.getName());
    }
}
