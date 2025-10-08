package wr;

import com.tencent.mm.autogen.events.RetransmitMsgEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum w4 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f416690d = null;

    w4() {
    }

    @Override // zq.q
    public Object get() {
        Object u4Var = this.f416690d;
        if (u4Var == null) {
            synchronized (this) {
                u4Var = this.f416690d;
                if (u4Var == null) {
                    u4Var = new u4();
                    this.f416690d = u4Var;
                }
            }
        }
        return (u4) u4Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return v4.f416686a;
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
        return Objects.equals(obj, RetransmitMsgEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(u4.class.getName());
    }
}
