package androidx.compose.foundation.lazy.layout;

/* loaded from: classes12.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final int f6071a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6072b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f6073c;

    public c(int i16, int i17, Object obj) {
        this.f6071a = i16;
        this.f6072b = i17;
        this.f6073c = obj;
        if (!(i16 >= 0)) {
            throw new IllegalArgumentException(("startIndex should be non-negative but was " + i16).toString());
        }
        if (i17 > 0) {
            return;
        }
        throw new IllegalArgumentException(("size should be positive but was " + i17).toString());
    }
}
