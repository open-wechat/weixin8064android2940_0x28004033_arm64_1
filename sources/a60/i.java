package a60;

import java.util.Collections;
import zq.q;

/* loaded from: classes5.dex */
public enum i implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f1378d = null;

    i() {
    }

    @Override // zq.q
    public Object get() {
        Object hVar = this.f1378d;
        if (hVar == null) {
            synchronized (this) {
                hVar = this.f1378d;
                if (hVar == null) {
                    hVar = new h();
                    this.f1378d = hVar;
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
