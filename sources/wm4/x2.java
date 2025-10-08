package wm4;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum x2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f393970d = null;

    x2() {
    }

    @Override // zq.q
    public Object get() {
        Object obj = this.f393970d;
        if (obj == null) {
            synchronized (this) {
                obj = this.f393970d;
                if (obj == null) {
                    obj = v2.f393946d;
                    this.f393970d = obj;
                }
            }
        }
        return (v2) obj;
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
        return "provider ".concat(v2.class.getName());
    }
}
