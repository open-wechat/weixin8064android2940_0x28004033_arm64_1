package se3;

import java.util.Collections;
import zq.q;

/* loaded from: classes.dex */
public enum n implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f355205d = null;

    n() {
    }

    @Override // zq.q
    public Object get() {
        Object lVar = this.f355205d;
        if (lVar == null) {
            synchronized (this) {
                lVar = this.f355205d;
                if (lVar == null) {
                    lVar = new l();
                    this.f355205d = lVar;
                }
            }
        }
        return (l) lVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return m.f355202a;
            case "creator":
                return Void.class;
            default:
                return null;
        }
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
        return "provider ".concat(l.class.getName());
    }
}
