package wr;

import com.tencent.mm.autogen.events.NotifyNewFriendRequestEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum k4 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f416606d = null;

    k4() {
    }

    @Override // zq.q
    public Object get() {
        Object i4Var = this.f416606d;
        if (i4Var == null) {
            synchronized (this) {
                i4Var = this.f416606d;
                if (i4Var == null) {
                    i4Var = new i4();
                    this.f416606d = i4Var;
                }
            }
        }
        return (i4) i4Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return j4.f416602a;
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
        return Objects.equals(obj, NotifyNewFriendRequestEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(i4.class.getName());
    }
}
