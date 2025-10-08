package l50;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum p implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f295830d = null;

    p() {
    }

    @Override // zq.q
    public Object get() {
        Object oVar = this.f295830d;
        if (oVar == null) {
            synchronized (this) {
                oVar = this.f295830d;
                if (oVar == null) {
                    oVar = new o();
                    this.f295830d = oVar;
                }
            }
        }
        return (o) oVar;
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
        return "provider ".concat(o.class.getName());
    }
}
