package cp4;

import com.tencent.mm.autogen.events.GetEmojiIsUseUnicodeEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum v implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f205257d = null;

    v() {
    }

    @Override // zq.q
    public Object get() {
        Object uVar = this.f205257d;
        if (uVar == null) {
            synchronized (this) {
                uVar = this.f205257d;
                if (uVar == null) {
                    uVar = new u();
                    this.f205257d = uVar;
                }
            }
        }
        return (u) uVar;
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
        return Objects.equals(obj, GetEmojiIsUseUnicodeEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(u.class.getName());
    }
}
