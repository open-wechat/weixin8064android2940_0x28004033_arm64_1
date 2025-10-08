package vu;

import com.tencent.mm.autogen.events.BrandEcsTmplMsgChangeEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum c implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f386157d = null;

    c() {
    }

    @Override // zq.q
    public Object get() {
        Object bVar = this.f386157d;
        if (bVar == null) {
            synchronized (this) {
                bVar = this.f386157d;
                if (bVar == null) {
                    bVar = new b();
                    this.f386157d = bVar;
                }
            }
        }
        return (b) bVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return Collections.EMPTY_LIST;
            case "creator":
                return Void.class;
            case "accountAware":
                return Boolean.FALSE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, BrandEcsTmplMsgChangeEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(b.class.getName());
    }
}
