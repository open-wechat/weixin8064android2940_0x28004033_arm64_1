package ta0;

import java.util.Collections;

/* loaded from: classes4.dex */
public enum x implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f362803d = null;

    x() {
    }

    @Override // zq.q
    public Object get() {
        Object wVar = this.f362803d;
        if (wVar == null) {
            synchronized (this) {
                wVar = this.f362803d;
                if (wVar == null) {
                    wVar = new w();
                    this.f362803d = wVar;
                }
            }
        }
        return (w) wVar;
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
        return "provider ".concat(w.class.getName());
    }
}
