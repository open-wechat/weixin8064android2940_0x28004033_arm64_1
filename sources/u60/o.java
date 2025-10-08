package u60;

import java.util.Collections;
import zq.q;

/* loaded from: classes.dex */
public enum o implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f370216d = null;

    o() {
    }

    @Override // zq.q
    public Object get() {
        Object nVar = this.f370216d;
        if (nVar == null) {
            synchronized (this) {
                nVar = this.f370216d;
                if (nVar == null) {
                    nVar = new n();
                    this.f370216d = nVar;
                }
            }
        }
        return (n) nVar;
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
        return "provider ".concat(n.class.getName());
    }
}
