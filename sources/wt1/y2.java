package wt1;

import com.tencent.mm.autogen.events.RePullEmojiInfoDescEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum y2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f417158d = null;

    y2() {
    }

    @Override // zq.q
    public Object get() {
        Object w2Var = this.f417158d;
        if (w2Var == null) {
            synchronized (this) {
                w2Var = this.f417158d;
                if (w2Var == null) {
                    w2Var = new w2();
                    this.f417158d = w2Var;
                }
            }
        }
        return (w2) w2Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return x2.f417155a;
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
        return Objects.equals(obj, RePullEmojiInfoDescEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(w2.class.getName());
    }
}
