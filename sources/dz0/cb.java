package dz0;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum cb implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f217115d = null;

    cb() {
    }

    @Override // zq.q
    public Object get() {
        Object bbVar = this.f217115d;
        if (bbVar == null) {
            synchronized (this) {
                bbVar = this.f217115d;
                if (bbVar == null) {
                    bbVar = new bb();
                    this.f217115d = bbVar;
                }
            }
        }
        return (bb) bbVar;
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
        return "provider ".concat(bb.class.getName());
    }
}
