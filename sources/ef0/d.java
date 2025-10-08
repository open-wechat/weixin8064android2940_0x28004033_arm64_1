package ef0;

import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class d extends WeakReference {
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        Object obj2 = ((d) obj).get();
        T t16 = get();
        if (obj2 != t16) {
            return t16 != 0 && t16.equals(obj2);
        }
        return true;
    }
}
