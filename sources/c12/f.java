package c12;

import com.tencent.mm.autogen.events.FavInitConfirmDialogContentEvent;
import java.util.Collections;
import java.util.Objects;
import zq.q;

/* loaded from: classes5.dex */
public enum f implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f19034d = null;

    f() {
    }

    @Override // zq.q
    public Object get() {
        Object eVar = this.f19034d;
        if (eVar == null) {
            synchronized (this) {
                eVar = this.f19034d;
                if (eVar == null) {
                    eVar = new e();
                    this.f19034d = eVar;
                }
            }
        }
        return (e) eVar;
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
        return Objects.equals(obj, FavInitConfirmDialogContentEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(e.class.getName());
    }
}
