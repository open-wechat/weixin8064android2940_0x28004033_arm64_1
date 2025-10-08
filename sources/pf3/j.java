package pf3;

import java.util.Collections;
import java.util.Objects;
import zq.q;

/* loaded from: classes.dex */
public enum j implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f326912d = null;

    j() {
    }

    @Override // zq.q
    public Object get() {
        Object iVar = this.f326912d;
        if (iVar == null) {
            synchronized (this) {
                iVar = this.f326912d;
                if (iVar == null) {
                    iVar = new i();
                    this.f326912d = iVar;
                }
            }
        }
        return (i) iVar;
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
        return Objects.equals(obj, "NewXmlOpenIMFriReqAcceptedInWxWork");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(i.class.getName());
    }
}
