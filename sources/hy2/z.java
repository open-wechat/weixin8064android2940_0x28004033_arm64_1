package hy2;

import com.tencent.mm.autogen.events.HotPatchApplyEvent;
import java.util.Objects;

/* loaded from: classes6.dex */
public enum z implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f265693d = null;

    z() {
    }

    @Override // zq.q
    public Object get() {
        Object obj = this.f265693d;
        if (obj == null) {
            synchronized (this) {
                obj = this.f265693d;
                if (obj == null) {
                    obj = (r) r.f265669f.b();
                    this.f265693d = obj;
                }
            }
        }
        return (r) obj;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return y.f265690a;
            case "creator":
                return r.class;
            case "accountAware":
                return Boolean.FALSE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, HotPatchApplyEvent.class);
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
