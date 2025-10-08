package ny1;

import java.util.Collections;
import zq.q;

/* loaded from: classes5.dex */
public enum c implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f315315d = null;

    c() {
    }

    @Override // zq.q
    public Object get() {
        Object bVar = this.f315315d;
        if (bVar == null) {
            synchronized (this) {
                bVar = this.f315315d;
                if (bVar == null) {
                    bVar = new b();
                    this.f315315d = bVar;
                }
            }
        }
        return (b) bVar;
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
        return "provider ".concat(b.class.getName());
    }
}
