package n80;

import java.util.Collections;
import java.util.Objects;
import zq.q;

/* loaded from: classes5.dex */
public enum p implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f309386d = null;

    p() {
    }

    @Override // zq.q
    public Object get() {
        Object oVar = this.f309386d;
        if (oVar == null) {
            synchronized (this) {
                oVar = this.f309386d;
                if (oVar == null) {
                    oVar = new o();
                    this.f309386d = oVar;
                }
            }
        }
        return (o) oVar;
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
        return Objects.equals(obj, cv4.a.ON_SPLASH);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(o.class.getName());
    }
}
