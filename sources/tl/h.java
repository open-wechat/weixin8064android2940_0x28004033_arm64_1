package tl;

import com.tencent.mm.autogen.events.BroadcastEvent;
import java.util.Objects;
import zq.q;

/* loaded from: classes5.dex */
public enum h implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f365383d = null;

    h() {
    }

    @Override // zq.q
    public Object get() {
        Object fVar = this.f365383d;
        if (fVar == null) {
            synchronized (this) {
                fVar = this.f365383d;
                if (fVar == null) {
                    fVar = new f();
                    this.f365383d = fVar;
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
                return g.f365380a;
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
        return Objects.equals(obj, BroadcastEvent.class);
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
