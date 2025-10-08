package wt1;

import com.tencent.mm.autogen.events.EmojiConfigEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum l implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f417104d = null;

    l() {
    }

    @Override // zq.q
    public Object get() {
        Object jVar = this.f417104d;
        if (jVar == null) {
            synchronized (this) {
                jVar = this.f417104d;
                if (jVar == null) {
                    jVar = new j();
                    this.f417104d = jVar;
                }
            }
        }
        return (j) jVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return k.f417101a;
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
        return Objects.equals(obj, EmojiConfigEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(j.class.getName());
    }
}
