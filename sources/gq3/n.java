package gq3;

import com.tencent.mm.autogen.events.MusicActionEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum n implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f255468d = null;

    n() {
    }

    @Override // zq.q
    public Object get() {
        Object mVar = this.f255468d;
        if (mVar == null) {
            synchronized (this) {
                mVar = this.f255468d;
                if (mVar == null) {
                    mVar = new m();
                    this.f255468d = mVar;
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
        return Objects.equals(obj, MusicActionEvent.class);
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
