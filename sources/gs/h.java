package gs;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum h implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f255552d = null;

    h() {
    }

    @Override // zq.q
    public Object get() {
        Object gVar = this.f255552d;
        if (gVar == null) {
            synchronized (this) {
                gVar = this.f255552d;
                if (gVar == null) {
                    gVar = new g();
                    this.f255552d = gVar;
                }
            }
        }
        return (g) gVar;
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
        return "provider ".concat(g.class.getName());
    }
}
