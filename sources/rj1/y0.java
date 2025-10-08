package rj1;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum y0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f346536d = null;

    y0() {
    }

    @Override // zq.q
    public Object get() {
        Object aVar = this.f346536d;
        if (aVar == null) {
            synchronized (this) {
                aVar = this.f346536d;
                if (aVar == null) {
                    aVar = new com.tencent.mm.plugin.brandservice.a();
                    this.f346536d = aVar;
                }
            }
        }
        return (com.tencent.mm.plugin.brandservice.a) aVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return x0.f346531a;
            case "creator":
                return Void.class;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, cv4.a.ASYNC);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(com.tencent.mm.plugin.brandservice.a.class.getName());
    }
}
