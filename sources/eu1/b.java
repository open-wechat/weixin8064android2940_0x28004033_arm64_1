package eu1;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum b implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f223975d = null;

    b() {
    }

    @Override // zq.q
    public Object get() {
        Object aVar = this.f223975d;
        if (aVar == null) {
            synchronized (this) {
                aVar = this.f223975d;
                if (aVar == null) {
                    aVar = new a();
                    this.f223975d = aVar;
                }
            }
        }
        return (a) aVar;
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
        return Objects.equals(obj, "EmojiBackup") || Objects.equals(obj, "EmotionBackup") || Objects.equals(obj, "SelfieEmojiBackup");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(a.class.getName());
    }
}
