package ho1;

import com.tencent.mm.autogen.events.WxFileIndexDirtyEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum q2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f263722d = null;

    q2() {
    }

    @Override // zq.q
    public Object get() {
        Object o2Var = this.f263722d;
        if (o2Var == null) {
            synchronized (this) {
                o2Var = this.f263722d;
                if (o2Var == null) {
                    o2Var = new o2();
                    this.f263722d = o2Var;
                }
            }
        }
        return (o2) o2Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return p2.f263713a;
            case "creator":
                return Void.class;
            case "accountAware":
                return Boolean.TRUE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, WxFileIndexDirtyEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(o2.class.getName());
    }
}
