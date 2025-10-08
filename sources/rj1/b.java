package rj1;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum b implements zq.q {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public volatile Object f346466d = null;

    b() {
    }

    @Override // zq.q
    public Object get() {
        Object aVar = this.f346466d;
        if (aVar == null) {
            synchronized (this) {
                aVar = this.f346466d;
                if (aVar == null) {
                    aVar = new a();
                    this.f346466d = aVar;
                }
            }
        }
        return (a) aVar;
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
        return "provider ".concat(a.class.getName());
    }
}
