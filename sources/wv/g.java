package wv;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum g implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f417562d = null;

    g() {
    }

    @Override // zq.q
    public Object get() {
        Object fVar = this.f417562d;
        if (fVar == null) {
            synchronized (this) {
                fVar = this.f417562d;
                if (fVar == null) {
                    fVar = new f();
                    this.f417562d = fVar;
                }
            }
        }
        return (f) fVar;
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
        return "provider ".concat(f.class.getName());
    }
}
