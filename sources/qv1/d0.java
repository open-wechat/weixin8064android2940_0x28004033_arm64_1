package qv1;

import com.tencent.mm.autogen.events.RtosWatchGetQuickReplyEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes4.dex */
public enum d0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f340437d = null;

    d0() {
    }

    @Override // zq.q
    public Object get() {
        Object c0Var = this.f340437d;
        if (c0Var == null) {
            synchronized (this) {
                c0Var = this.f340437d;
                if (c0Var == null) {
                    c0Var = new c0();
                    this.f340437d = c0Var;
                }
            }
        }
        return (c0) c0Var;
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
        return Objects.equals(obj, RtosWatchGetQuickReplyEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(c0.class.getName());
    }
}
