package d45;

import com.tencent.mm.autogen.events.ForwardChattingReportStartEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum b0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f208140d = null;

    b0() {
    }

    @Override // zq.q
    public Object get() {
        Object zVar = this.f208140d;
        if (zVar == null) {
            synchronized (this) {
                zVar = this.f208140d;
                if (zVar == null) {
                    zVar = new z();
                    this.f208140d = zVar;
                }
            }
        }
        return (z) zVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return a0.f208136a;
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
        return Objects.equals(obj, ForwardChattingReportStartEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(z.class.getName());
    }
}
