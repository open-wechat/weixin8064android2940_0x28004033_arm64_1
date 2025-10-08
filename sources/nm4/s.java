package nm4;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum s implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f312798d = null;

    s() {
    }

    @Override // zq.q
    public Object get() {
        Object rVar = this.f312798d;
        if (rVar == null) {
            synchronized (this) {
                rVar = this.f312798d;
                if (rVar == null) {
                    rVar = new r();
                    this.f312798d = rVar;
                }
            }
        }
        return (r) rVar;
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
        return "provider ".concat(r.class.getName());
    }
}
