package wt1;

import com.tencent.mm.autogen.events.CheckEmojiFileEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum f implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f417079d = null;

    f() {
    }

    @Override // zq.q
    public Object get() {
        Object dVar = this.f417079d;
        if (dVar == null) {
            synchronized (this) {
                dVar = this.f417079d;
                if (dVar == null) {
                    dVar = new d();
                    this.f417079d = dVar;
                }
            }
        }
        return (d) dVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return e.f417076a;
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
        return Objects.equals(obj, CheckEmojiFileEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(d.class.getName());
    }
}
