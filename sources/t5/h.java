package t5;

import java.util.HashSet;
import java.util.Set;

/* loaded from: classes11.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final Set f361486a = new HashSet();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h.class != obj.getClass()) {
            return false;
        }
        return this.f361486a.equals(((h) obj).f361486a);
    }

    public int hashCode() {
        return this.f361486a.hashCode();
    }
}
