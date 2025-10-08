package wh4;

import com.tencent.mm.autogen.events.LocalCheckResUpdateCacheFileEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum w implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f392158d = null;

    w() {
    }

    @Override // zq.q
    public Object get() {
        Object uVar = this.f392158d;
        if (uVar == null) {
            synchronized (this) {
                uVar = this.f392158d;
                if (uVar == null) {
                    uVar = new u();
                    this.f392158d = uVar;
                }
            }
        }
        return (u) uVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return v.f392155a;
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
        return Objects.equals(obj, LocalCheckResUpdateCacheFileEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(u.class.getName());
    }
}
