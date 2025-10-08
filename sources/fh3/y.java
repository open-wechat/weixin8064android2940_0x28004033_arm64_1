package fh3;

import com.tencent.mm.autogen.events.RollbackTencentNewsEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum y implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f229378d = null;

    y() {
    }

    @Override // zq.q
    public Object get() {
        Object wVar = this.f229378d;
        if (wVar == null) {
            synchronized (this) {
                wVar = this.f229378d;
                if (wVar == null) {
                    wVar = new w();
                    this.f229378d = wVar;
                }
            }
        }
        return (w) wVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return x.f229375a;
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
        return Objects.equals(obj, RollbackTencentNewsEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(w.class.getName());
    }
}
