package o30;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum x implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f316273d = null;

    x() {
    }

    @Override // zq.q
    public Object get() {
        Object wVar = this.f316273d;
        if (wVar == null) {
            synchronized (this) {
                wVar = this.f316273d;
                if (wVar == null) {
                    wVar = new w();
                    this.f316273d = wVar;
                }
            }
        }
        return (w) wVar;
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
        return "provider ".concat(w.class.getName());
    }
}
