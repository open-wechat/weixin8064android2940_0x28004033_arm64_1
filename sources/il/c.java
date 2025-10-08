package il;

import java.util.Collections;
import zq.q;

/* loaded from: classes.dex */
public enum c implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f270789d = null;

    c() {
    }

    @Override // zq.q
    public Object get() {
        Object bVar = this.f270789d;
        if (bVar == null) {
            synchronized (this) {
                bVar = this.f270789d;
                if (bVar == null) {
                    bVar = new b();
                    this.f270789d = bVar;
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
