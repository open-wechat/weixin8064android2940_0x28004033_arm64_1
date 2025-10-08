package kk2;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum y implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f290896d = null;

    y() {
    }

    @Override // zq.q
    public Object get() {
        Object xVar = this.f290896d;
        if (xVar == null) {
            synchronized (this) {
                xVar = this.f290896d;
                if (xVar == null) {
                    xVar = new x();
                    this.f290896d = xVar;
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
