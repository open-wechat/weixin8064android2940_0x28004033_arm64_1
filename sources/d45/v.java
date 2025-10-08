package d45;

import com.tencent.mm.autogen.events.ForwardChattingReportEndEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum v implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f208163d = null;

    v() {
    }

    @Override // zq.q
    public Object get() {
        Object tVar = this.f208163d;
        if (tVar == null) {
            synchronized (this) {
                tVar = this.f208163d;
                if (tVar == null) {
                    tVar = new t();
                    this.f208163d = tVar;
                }
            }
        }
        return (t) tVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return u.f208160a;
            case "creator":
                return Void.class;
            case "accountAware":
                return Boolean.TRUE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, ForwardChattingReportEndEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(t.class.getName());
    }
}
