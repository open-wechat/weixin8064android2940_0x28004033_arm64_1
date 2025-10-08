package xr;

import java.util.Collections;

/* loaded from: classes.dex */
public enum f implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f427128d = null;

    f() {
    }

    @Override // zq.q
    public Object get() {
        Object eVar = this.f427128d;
        if (eVar == null) {
            synchronized (this) {
                eVar = this.f427128d;
                if (eVar == null) {
                    eVar = new e();
                    this.f427128d = eVar;
                }
            }
        }
        return (e) eVar;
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
        return "provider ".concat(e.class.getName());
    }
}
