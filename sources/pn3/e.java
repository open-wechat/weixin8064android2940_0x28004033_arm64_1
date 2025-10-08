package pn3;

import com.tencent.mm.autogen.events.DecodeQRCodeInImageSyncEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum e implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f329071d = null;

    e() {
    }

    @Override // zq.q
    public Object get() {
        Object dVar = this.f329071d;
        if (dVar == null) {
            synchronized (this) {
                dVar = this.f329071d;
                if (dVar == null) {
                    dVar = new d();
                    this.f329071d = dVar;
                }
            }
        }
        return (d) dVar;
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
        return Objects.equals(obj, DecodeQRCodeInImageSyncEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(d.class.getName());
    }
}
