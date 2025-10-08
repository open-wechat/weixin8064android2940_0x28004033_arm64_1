package qv1;

import com.tencent.mm.autogen.events.LogoutEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum z implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f340465d = null;

    z() {
    }

    @Override // zq.q
    public Object get() {
        Object yVar = this.f340465d;
        if (yVar == null) {
            synchronized (this) {
                yVar = this.f340465d;
                if (yVar == null) {
                    yVar = new y();
                    this.f340465d = yVar;
                }
            }
        }
        return (y) yVar;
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
        return Objects.equals(obj, LogoutEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(y.class.getName());
    }
}
