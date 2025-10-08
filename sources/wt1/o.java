package wt1;

import com.tencent.mm.autogen.events.EmojiFileCheckerEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum o implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f417117d = null;

    o() {
    }

    @Override // zq.q
    public Object get() {
        Object mVar = this.f417117d;
        if (mVar == null) {
            synchronized (this) {
                mVar = this.f417117d;
                if (mVar == null) {
                    mVar = new m();
                    this.f417117d = mVar;
                }
            }
        }
        return (m) mVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return n.f417110a;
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
        return Objects.equals(obj, EmojiFileCheckerEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(m.class.getName());
    }
}
