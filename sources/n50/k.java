package n50;

import com.tencent.mm.plugin.appbrand.jsapi.p6;
import com.tencent.mm.plugin.appbrand.jsapi.r6;
import java.util.Collections;
import java.util.Objects;
import zq.q;

/* loaded from: classes.dex */
public enum k implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f308910d = null;

    k() {
    }

    @Override // zq.q
    public Object get() {
        Object jVar = this.f308910d;
        if (jVar == null) {
            synchronized (this) {
                jVar = this.f308910d;
                if (jVar == null) {
                    jVar = new j();
                    this.f308910d = jVar;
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
        return Objects.equals(obj, Integer.valueOf(p6.CTRL_INDEX)) || Objects.equals(obj, Integer.valueOf(r6.CTRL_INDEX)) || Objects.equals(obj, 987) || Objects.equals(obj, 986);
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
