package cg4;

import com.tencent.mm.autogen.events.GetA8KeyRedirectEvent;
import com.tencent.mm.autogen.events.PayAuthNativeEvent;
import java.util.Objects;
import zq.q;

/* loaded from: classes5.dex */
public enum g implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f23715d = null;

    g() {
    }

    @Override // zq.q
    public Object get() {
        Object eVar = this.f23715d;
        if (eVar == null) {
            synchronized (this) {
                eVar = this.f23715d;
                if (eVar == null) {
                    eVar = new e();
                    this.f23715d = eVar;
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
                return f.f23712a;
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
        return Objects.equals(obj, GetA8KeyRedirectEvent.class) || Objects.equals(obj, PayAuthNativeEvent.class);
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
