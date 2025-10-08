package wv;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum k implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f417570d = null;

    k() {
    }

    @Override // zq.q
    public Object get() {
        Object jVar = this.f417570d;
        if (jVar == null) {
            synchronized (this) {
                jVar = this.f417570d;
                if (jVar == null) {
                    jVar = new j();
                    this.f417570d = jVar;
                }
            }
        }
        return (j) jVar;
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
        return "provider ".concat(j.class.getName());
    }
}
