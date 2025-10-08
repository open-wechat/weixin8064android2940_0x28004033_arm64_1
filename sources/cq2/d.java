package cq2;

import com.tencent.mm.autogen.events.CloseFingerPrintEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum d implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f205280d = null;

    d() {
    }

    @Override // zq.q
    public Object get() {
        Object bVar = this.f205280d;
        if (bVar == null) {
            synchronized (this) {
                bVar = this.f205280d;
                if (bVar == null) {
                    bVar = new b();
                    this.f205280d = bVar;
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
                return c.f205275a;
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
        return Objects.equals(obj, CloseFingerPrintEvent.class);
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
