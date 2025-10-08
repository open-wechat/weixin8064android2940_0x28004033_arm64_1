package dq1;

import java.util.Objects;
import zq.q;

/* loaded from: classes5.dex */
public enum l implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f215464d = null;

    l() {
    }

    @Override // zq.q
    public Object get() {
        Object iVar = this.f215464d;
        if (iVar == null) {
            synchronized (this) {
                iVar = this.f215464d;
                if (iVar == null) {
                    iVar = new i();
                    this.f215464d = iVar;
                }
            }
        }
        return (i) iVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return j.f215460a;
            case "onProcess":
                return k.f215461a;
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
        return "provider ".concat(i.class.getName());
    }
}
