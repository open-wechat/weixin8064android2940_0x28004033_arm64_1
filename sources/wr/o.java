package wr;

import com.tencent.mm.autogen.events.CreateOrJoinChatroomEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum o implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f416634d = null;

    o() {
    }

    @Override // zq.q
    public Object get() {
        Object mVar = this.f416634d;
        if (mVar == null) {
            synchronized (this) {
                mVar = this.f416634d;
                if (mVar == null) {
                    mVar = new m();
                    this.f416634d = mVar;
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
                return n.f416621a;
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
        return Objects.equals(obj, CreateOrJoinChatroomEvent.class);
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
