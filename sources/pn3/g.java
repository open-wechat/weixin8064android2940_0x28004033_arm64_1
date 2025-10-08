package pn3;

import com.tencent.mm.autogen.events.DestroyPreloadedWebViewEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum g implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f329074d = null;

    g() {
    }

    @Override // zq.q
    public Object get() {
        Object fVar = this.f329074d;
        if (fVar == null) {
            synchronized (this) {
                fVar = this.f329074d;
                if (fVar == null) {
                    fVar = new f();
                    this.f329074d = fVar;
                }
            }
        }
        return (f) fVar;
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
        return Objects.equals(obj, DestroyPreloadedWebViewEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(f.class.getName());
    }
}
