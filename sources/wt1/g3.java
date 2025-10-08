package wt1;

import com.tencent.mm.autogen.events.UploadEmojiMsgEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum g3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f417087d = null;

    g3() {
    }

    @Override // zq.q
    public Object get() {
        Object e3Var = this.f417087d;
        if (e3Var == null) {
            synchronized (this) {
                e3Var = this.f417087d;
                if (e3Var == null) {
                    e3Var = new e3();
                    this.f417087d = e3Var;
                }
            }
        }
        return (e3) e3Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return f3.f417084a;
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
        return Objects.equals(obj, UploadEmojiMsgEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(e3.class.getName());
    }
}
