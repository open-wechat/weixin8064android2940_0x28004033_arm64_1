package js0;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum l8 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f283604d = null;

    l8() {
    }

    @Override // zq.q
    public Object get() {
        Object k8Var = this.f283604d;
        if (k8Var == null) {
            synchronized (this) {
                k8Var = this.f283604d;
                if (k8Var == null) {
                    k8Var = new k8();
                    this.f283604d = k8Var;
                }
            }
        }
        return (k8) k8Var;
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
        return "provider ".concat(k8.class.getName());
    }
}
