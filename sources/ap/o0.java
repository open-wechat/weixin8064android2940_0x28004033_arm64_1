package ap;

import java.util.Collections;

/* loaded from: classes.dex */
public enum o0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f8403d = null;

    o0() {
    }

    @Override // zq.q
    public Object get() {
        Object iVar = this.f8403d;
        if (iVar == null) {
            synchronized (this) {
                iVar = this.f8403d;
                if (iVar == null) {
                    iVar = new i();
                    this.f8403d = iVar;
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
