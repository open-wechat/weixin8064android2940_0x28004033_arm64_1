package kv0;

import java.util.Collections;
import java.util.Objects;
import zq.q;

/* loaded from: classes.dex */
public enum m implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f294219d = null;

    m() {
    }

    @Override // zq.q
    public Object get() {
        Object lVar = this.f294219d;
        if (lVar == null) {
            synchronized (this) {
                lVar = this.f294219d;
                if (lVar == null) {
                    lVar = new l();
                    this.f294219d = lVar;
                }
            }
        }
        return (l) lVar;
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
        return Objects.equals(obj, "NewXmlUpgradeAssociateChatRoom") || Objects.equals(obj, "mmchatroombarannouncememt");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(l.class.getName());
    }
}
