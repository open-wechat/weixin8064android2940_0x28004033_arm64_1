package ep1;

import com.tencent.mm.autogen.events.CollectRcvVoiceEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum m1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f222804d = null;

    m1() {
    }

    @Override // zq.q
    public Object get() {
        Object l1Var = this.f222804d;
        if (l1Var == null) {
            synchronized (this) {
                l1Var = this.f222804d;
                if (l1Var == null) {
                    l1Var = new l1();
                    this.f222804d = l1Var;
                }
            }
        }
        return (l1) l1Var;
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
        return Objects.equals(obj, CollectRcvVoiceEvent.class) || Objects.equals(obj, Integer.valueOf(p41.n0.CTRL_INDEX)) || Objects.equals(obj, 1317);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(l1.class.getName());
    }
}
