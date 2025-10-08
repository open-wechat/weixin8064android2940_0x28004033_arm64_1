package mk1;

import com.tencent.mm.autogen.events.BypNotifyActionEvent;
import java.util.Collections;
import java.util.Objects;
import zq.q;

/* loaded from: classes5.dex */
public enum b implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f305678d = null;

    b() {
    }

    @Override // zq.q
    public Object get() {
        Object aVar = this.f305678d;
        if (aVar == null) {
            synchronized (this) {
                aVar = this.f305678d;
                if (aVar == null) {
                    aVar = new a();
                    this.f305678d = aVar;
                }
            }
        }
        return (a) aVar;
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
        return Objects.equals(obj, BypNotifyActionEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(a.class.getName());
    }
}
