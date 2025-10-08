package oc4;

import java.util.Collections;

/* loaded from: classes4.dex */
public enum y implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f317922d = null;

    y() {
    }

    @Override // zq.q
    public Object get() {
        Object xVar = this.f317922d;
        if (xVar == null) {
            synchronized (this) {
                xVar = this.f317922d;
                if (xVar == null) {
                    xVar = new x();
                    this.f317922d = xVar;
                }
            }
        }
        return (x) xVar;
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
        return "provider ".concat(x.class.getName());
    }
}
