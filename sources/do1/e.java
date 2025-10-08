package do1;

import java.util.Collections;
import zq.q;

/* loaded from: classes.dex */
public enum e implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f215168d = null;

    e() {
    }

    @Override // zq.q
    public Object get() {
        Object dVar = this.f215168d;
        if (dVar == null) {
            synchronized (this) {
                dVar = this.f215168d;
                if (dVar == null) {
                    dVar = new d();
                    this.f215168d = dVar;
                }
            }
        }
        return (d) dVar;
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
        return "provider ".concat(d.class.getName());
    }
}
