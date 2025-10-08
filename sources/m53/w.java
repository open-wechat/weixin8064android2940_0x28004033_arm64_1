package m53;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum w implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f302731d = null;

    w() {
    }

    @Override // zq.q
    public Object get() {
        Object vVar = this.f302731d;
        if (vVar == null) {
            synchronized (this) {
                vVar = this.f302731d;
                if (vVar == null) {
                    vVar = new v();
                    this.f302731d = vVar;
                }
            }
        }
        return (v) vVar;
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
        return "provider ".concat(v.class.getName());
    }
}
