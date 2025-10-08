package ub3;

import com.tencent.mm.autogen.events.MyLifeAroundPreloadEvent;
import com.tencent.mm.autogen.events.PostSyncTaskEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum p implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f371865d = null;

    p() {
    }

    @Override // zq.q
    public Object get() {
        Object oVar = this.f371865d;
        if (oVar == null) {
            synchronized (this) {
                oVar = this.f371865d;
                if (oVar == null) {
                    oVar = new o();
                    this.f371865d = oVar;
                }
            }
        }
        return (o) oVar;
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
        return Objects.equals(obj, MyLifeAroundPreloadEvent.class) || Objects.equals(obj, PostSyncTaskEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(o.class.getName());
    }
}
