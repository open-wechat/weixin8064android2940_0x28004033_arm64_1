package tb;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* loaded from: classes11.dex */
public abstract class u implements i0 {

    /* renamed from: d */
    public transient Set f362940d;

    /* renamed from: e */
    public transient Collection f362941e;

    /* renamed from: f */
    public transient Map f362942f;

    public abstract Map a();

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i0)) {
            return false;
        }
        return ((e) ((a) this).a()).equals(((a) ((i0) obj)).a());
    }

    public int hashCode() {
        return ((e) a()).hashCode();
    }

    public String toString() {
        return a().toString();
    }
}
