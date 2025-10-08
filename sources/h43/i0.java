package h43;

import com.tencent.mm.autogen.events.PostSyncTaskEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum i0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f259017d = null;

    i0() {
    }

    @Override // zq.q
    public Object get() {
        Object h0Var = this.f259017d;
        if (h0Var == null) {
            synchronized (this) {
                h0Var = this.f259017d;
                if (h0Var == null) {
                    h0Var = new h0();
                    this.f259017d = h0Var;
                }
            }
        }
        return (h0) h0Var;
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
        return Objects.equals(obj, PostSyncTaskEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(h0.class.getName());
    }
}
