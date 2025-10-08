package nf3;

import com.tencent.mm.autogen.events.ProductOperationEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum g implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f310897d = null;

    g() {
    }

    @Override // zq.q
    public Object get() {
        Object eVar = this.f310897d;
        if (eVar == null) {
            synchronized (this) {
                eVar = this.f310897d;
                if (eVar == null) {
                    eVar = new e();
                    this.f310897d = eVar;
                }
            }
        }
        return (e) eVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return f.f310894a;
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
        return Objects.equals(obj, ProductOperationEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(e.class.getName());
    }
}
