package o10;

import java.util.Collections;

/* loaded from: classes.dex */
public enum v implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f315927d = null;

    v() {
    }

    @Override // zq.q
    public Object get() {
        Object uVar = this.f315927d;
        if (uVar == null) {
            synchronized (this) {
                uVar = this.f315927d;
                if (uVar == null) {
                    uVar = new u();
                    this.f315927d = uVar;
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
