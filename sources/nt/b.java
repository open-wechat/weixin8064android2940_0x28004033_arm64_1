package nt;

import java.util.Collections;
import zq.q;

/* loaded from: classes5.dex */
public enum b implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f314074d = null;

    b() {
    }

    @Override // zq.q
    public Object get() {
        Object aVar = this.f314074d;
        if (aVar == null) {
            synchronized (this) {
                aVar = this.f314074d;
                if (aVar == null) {
                    aVar = new a();
                    this.f314074d = aVar;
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
