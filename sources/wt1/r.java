package wt1;

import com.tencent.mm.autogen.events.EmojiFileCleanTaskEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum r implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f417126d = null;

    r() {
    }

    @Override // zq.q
    public Object get() {
        Object pVar = this.f417126d;
        if (pVar == null) {
            synchronized (this) {
                pVar = this.f417126d;
                if (pVar == null) {
                    pVar = new p();
                    this.f417126d = pVar;
                }
            }
        }
        return (p) pVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return q.f417123a;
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
        return Objects.equals(obj, EmojiFileCleanTaskEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(p.class.getName());
    }
}
