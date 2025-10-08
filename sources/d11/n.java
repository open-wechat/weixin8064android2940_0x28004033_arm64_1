package d11;

import com.tencent.mm.autogen.events.DeleteMsgEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum n implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f207443d = null;

    n() {
    }

    @Override // zq.q
    public Object get() {
        Object mVar = this.f207443d;
        if (mVar == null) {
            synchronized (this) {
                mVar = this.f207443d;
                if (mVar == null) {
                    mVar = new m();
                    this.f207443d = mVar;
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
        return Objects.equals(obj, DeleteMsgEvent.class);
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
