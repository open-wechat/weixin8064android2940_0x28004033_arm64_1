package r50;

import java.util.Collections;
import zq.q;

/* loaded from: classes4.dex */
public enum f implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f342050d = null;

    f() {
    }

    @Override // zq.q
    public Object get() {
        Object eVar = this.f342050d;
        if (eVar == null) {
            synchronized (this) {
                eVar = this.f342050d;
                if (eVar == null) {
                    eVar = new e();
                    this.f342050d = eVar;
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
