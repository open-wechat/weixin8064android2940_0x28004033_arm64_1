package a91;

import com.tencent.mm.autogen.events.ChangeLanguageEvent;
import java.util.Collections;
import java.util.Objects;
import zq.q;

/* loaded from: classes5.dex */
public enum e implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f1765d = null;

    e() {
    }

    @Override // zq.q
    public Object get() {
        Object dVar = this.f1765d;
        if (dVar == null) {
            synchronized (this) {
                dVar = this.f1765d;
                if (dVar == null) {
                    dVar = new d();
                    this.f1765d = dVar;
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
        return Objects.equals(obj, ChangeLanguageEvent.class);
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
