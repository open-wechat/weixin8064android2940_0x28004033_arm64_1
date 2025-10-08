package lo;

import java.util.Collections;
import zq.q;

/* loaded from: classes4.dex */
public enum i implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f298871d = null;

    i() {
    }

    @Override // zq.q
    public Object get() {
        Object hVar = this.f298871d;
        if (hVar == null) {
            synchronized (this) {
                hVar = this.f298871d;
                if (hVar == null) {
                    hVar = new h();
                    this.f298871d = hVar;
                }
            }
        }
        return (h) hVar;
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
        return "provider ".concat(h.class.getName());
    }
}
