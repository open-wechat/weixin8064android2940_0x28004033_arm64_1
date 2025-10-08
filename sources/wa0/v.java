package wa0;

import java.util.Collections;

/* loaded from: classes.dex */
public enum v implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f390079d = null;

    v() {
    }

    @Override // zq.q
    public Object get() {
        Object uVar = this.f390079d;
        if (uVar == null) {
            synchronized (this) {
                uVar = this.f390079d;
                if (uVar == null) {
                    uVar = new u();
                    this.f390079d = uVar;
                }
            }
        }
        return (u) uVar;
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
        return "provider ".concat(u.class.getName());
    }
}
