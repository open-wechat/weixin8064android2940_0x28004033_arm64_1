package m62;

import com.tencent.mm.autogen.events.FeedUpdateEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum b0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f302857d = null;

    b0() {
    }

    @Override // zq.q
    public Object get() {
        Object rVar = this.f302857d;
        if (rVar == null) {
            synchronized (this) {
                rVar = this.f302857d;
                if (rVar == null) {
                    rVar = new r();
                    this.f302857d = rVar;
                }
            }
        }
        return (r) rVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return a0.f302853a;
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
        return Objects.equals(obj, FeedUpdateEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(r.class.getName());
    }
}
