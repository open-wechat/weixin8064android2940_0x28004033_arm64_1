package i32;

import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final Object f266598a;

    /* renamed from: b, reason: collision with root package name */
    public final int f266599b;

    public l(Object obj, int i16) {
        this.f266598a = obj;
        this.f266599b = i16;
    }

    public boolean equals(Object obj) {
        return o.b(this.f266598a, obj);
    }

    public int hashCode() {
        Object obj = this.f266598a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }
}
