package x10;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum z implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f419394d = null;

    z() {
    }

    @Override // zq.q
    public Object get() {
        Object yVar = this.f419394d;
        if (yVar == null) {
            synchronized (this) {
                yVar = this.f419394d;
                if (yVar == null) {
                    yVar = new y();
                    this.f419394d = yVar;
                }
            }
        }
        return (y) yVar;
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
        return "provider ".concat(y.class.getName());
    }
}
