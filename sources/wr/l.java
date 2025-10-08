package wr;

import com.tencent.mm.autogen.events.ChooseCardFromWXEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum l implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f416610d = null;

    l() {
    }

    @Override // zq.q
    public Object get() {
        Object jVar = this.f416610d;
        if (jVar == null) {
            synchronized (this) {
                jVar = this.f416610d;
                if (jVar == null) {
                    jVar = new j();
                    this.f416610d = jVar;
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
                return k.f416603a;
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
        return Objects.equals(obj, ChooseCardFromWXEvent.class);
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
