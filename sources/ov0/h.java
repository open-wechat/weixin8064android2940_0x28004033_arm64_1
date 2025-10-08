package ov0;

import java.util.Collections;
import java.util.Objects;
import zq.q;

/* loaded from: classes5.dex */
public enum h implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f322610d = null;

    h() {
    }

    @Override // zq.q
    public Object get() {
        Object aVar = this.f322610d;
        if (aVar == null) {
            synchronized (this) {
                aVar = this.f322610d;
                if (aVar == null) {
                    aVar = new com.tencent.mm.modelrecovery.a();
                    this.f322610d = aVar;
                }
            }
        }
        return (com.tencent.mm.modelrecovery.a) aVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return g.f322607a;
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
        return "provider ".concat(com.tencent.mm.modelrecovery.a.class.getName());
    }
}
