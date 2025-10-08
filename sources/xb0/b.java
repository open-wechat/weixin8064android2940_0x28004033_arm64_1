package xb0;

import java.util.Collections;

/* loaded from: classes4.dex */
public enum b implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f422030d = null;

    b() {
    }

    @Override // zq.q
    public Object get() {
        Object aVar = this.f422030d;
        if (aVar == null) {
            synchronized (this) {
                aVar = this.f422030d;
                if (aVar == null) {
                    aVar = new a();
                    this.f422030d = aVar;
                }
            }
        }
        return (a) aVar;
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
        return "provider ".concat(a.class.getName());
    }
}
