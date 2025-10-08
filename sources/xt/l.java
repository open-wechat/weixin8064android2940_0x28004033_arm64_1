package xt;

import java.util.Collections;

/* loaded from: classes.dex */
public enum l implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f427557d = null;

    l() {
    }

    @Override // zq.q
    public Object get() {
        Object kVar = this.f427557d;
        if (kVar == null) {
            synchronized (this) {
                kVar = this.f427557d;
                if (kVar == null) {
                    kVar = new k();
                    this.f427557d = kVar;
                }
            }
        }
        return (k) kVar;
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
        return "provider ".concat(k.class.getName());
    }
}
