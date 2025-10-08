package u40;

import java.util.Collections;

/* loaded from: classes4.dex */
public enum t implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f369850d = null;

    t() {
    }

    @Override // zq.q
    public Object get() {
        Object sVar = this.f369850d;
        if (sVar == null) {
            synchronized (this) {
                sVar = this.f369850d;
                if (sVar == null) {
                    sVar = new s();
                    this.f369850d = sVar;
                }
            }
        }
        return (s) sVar;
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
        return "provider ".concat(s.class.getName());
    }
}
