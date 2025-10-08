package r10;

import java.util.Collections;
import zq.q;

/* loaded from: classes5.dex */
public enum l implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f341378d = null;

    l() {
    }

    @Override // zq.q
    public Object get() {
        Object kVar = this.f341378d;
        if (kVar == null) {
            synchronized (this) {
                kVar = this.f341378d;
                if (kVar == null) {
                    kVar = new k();
                    this.f341378d = kVar;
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
