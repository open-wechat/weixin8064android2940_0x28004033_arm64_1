package kw;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum n implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f294332d = null;

    n() {
    }

    @Override // zq.q
    public Object get() {
        Object mVar = this.f294332d;
        if (mVar == null) {
            synchronized (this) {
                mVar = this.f294332d;
                if (mVar == null) {
                    mVar = new m();
                    this.f294332d = mVar;
                }
            }
        }
        return (m) mVar;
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
        return "provider ".concat(m.class.getName());
    }
}
