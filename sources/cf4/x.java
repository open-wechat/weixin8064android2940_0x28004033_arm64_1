package cf4;

import java.util.Collections;

/* loaded from: classes.dex */
public enum x implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f23480d = null;

    x() {
    }

    @Override // zq.q
    public Object get() {
        Object eVar = this.f23480d;
        if (eVar == null) {
            synchronized (this) {
                eVar = this.f23480d;
                if (eVar == null) {
                    eVar = new e();
                    this.f23480d = eVar;
                }
            }
        }
        return (e) eVar;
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
        return "provider ".concat(e.class.getName());
    }
}
