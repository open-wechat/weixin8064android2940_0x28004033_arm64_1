package t80;

import java.util.Collections;
import zq.q;

/* loaded from: classes.dex */
public enum f implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f362268d = null;

    f() {
    }

    @Override // zq.q
    public Object get() {
        Object eVar = this.f362268d;
        if (eVar == null) {
            synchronized (this) {
                eVar = this.f362268d;
                if (eVar == null) {
                    eVar = new e();
                    this.f362268d = eVar;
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
