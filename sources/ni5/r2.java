package ni5;

import java.lang.reflect.Type;
import java.util.Arrays;

/* loaded from: classes11.dex */
public final class r2 implements Type {

    /* renamed from: d, reason: collision with root package name */
    public final Type[] f311761d;

    /* renamed from: e, reason: collision with root package name */
    public final int f311762e;

    public r2(Type[] types) {
        kotlin.jvm.internal.o.g(types, "types");
        this.f311761d = types;
        this.f311762e = Arrays.hashCode(types);
    }

    public boolean equals(Object obj) {
        if (obj instanceof r2) {
            if (Arrays.equals(this.f311761d, ((r2) obj).f311761d)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.reflect.Type
    public String getTypeName() {
        return ph5.z.Y(this.f311761d, ", ", "[", "]", 0, null, null, 56, null);
    }

    public int hashCode() {
        return this.f311762e;
    }

    public String toString() {
        return getTypeName();
    }
}
