package i60;

import java.util.Collections;

/* loaded from: classes4.dex */
public enum r implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f267184d = null;

    r() {
    }

    @Override // zq.q
    public Object get() {
        Object qVar = this.f267184d;
        if (qVar == null) {
            synchronized (this) {
                qVar = this.f267184d;
                if (qVar == null) {
                    qVar = new q();
                    this.f267184d = qVar;
                }
            }
        }
        return (q) qVar;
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
        return "provider ".concat(q.class.getName());
    }
}
