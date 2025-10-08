package hp3;

import java.util.Collections;
import java.util.Objects;
import zq.q;

/* loaded from: classes5.dex */
public enum l implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f264305d = null;

    l() {
    }

    @Override // zq.q
    public Object get() {
        Object jVar = this.f264305d;
        if (jVar == null) {
            synchronized (this) {
                jVar = this.f264305d;
                if (jVar == null) {
                    jVar = new j();
                    this.f264305d = jVar;
                }
            }
        }
        return (j) jVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return k.f264302a;
            case "creator":
                return Void.class;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, cv4.a.ON_SPLASH);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(j.class.getName());
    }
}
