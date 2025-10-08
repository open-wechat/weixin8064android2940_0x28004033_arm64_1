package gx;

import java.util.Collections;

/* loaded from: classes.dex */
public enum f implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f256694d = null;

    f() {
    }

    @Override // zq.q
    public Object get() {
        Object eVar = this.f256694d;
        if (eVar == null) {
            synchronized (this) {
                eVar = this.f256694d;
                if (eVar == null) {
                    eVar = new e();
                    this.f256694d = eVar;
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
