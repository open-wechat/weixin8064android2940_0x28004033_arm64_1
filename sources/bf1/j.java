package bf1;

import java.util.Collections;

/* loaded from: classes.dex */
public enum j implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f15029d = null;

    j() {
    }

    @Override // zq.q
    public Object get() {
        Object iVar = this.f15029d;
        if (iVar == null) {
            synchronized (this) {
                iVar = this.f15029d;
                if (iVar == null) {
                    iVar = new i();
                    this.f15029d = iVar;
                }
            }
        }
        return (i) iVar;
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
        return "provider ".concat(i.class.getName());
    }
}
