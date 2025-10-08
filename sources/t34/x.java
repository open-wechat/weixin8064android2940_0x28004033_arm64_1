package t34;

import com.tencent.mm.autogen.events.TalkRoomeStatusBarHideEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum x implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f360645d = null;

    x() {
    }

    @Override // zq.q
    public Object get() {
        Object wVar = this.f360645d;
        if (wVar == null) {
            synchronized (this) {
                wVar = this.f360645d;
                if (wVar == null) {
                    wVar = new w();
                    this.f360645d = wVar;
                }
            }
        }
        return (w) wVar;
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
        return Objects.equals(obj, TalkRoomeStatusBarHideEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(w.class.getName());
    }
}
