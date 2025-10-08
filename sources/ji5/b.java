package ji5;

import ph5.a0;

/* loaded from: classes8.dex */
public final class b extends a0 {

    /* renamed from: d, reason: collision with root package name */
    public final int f280334d;

    /* renamed from: e, reason: collision with root package name */
    public final int f280335e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f280336f;

    /* renamed from: g, reason: collision with root package name */
    public int f280337g;

    public b(char c16, char c17, int i16) {
        this.f280334d = i16;
        this.f280335e = c17;
        boolean z16 = true;
        if (i16 <= 0 ? kotlin.jvm.internal.o.i(c16, c17) < 0 : kotlin.jvm.internal.o.i(c16, c17) > 0) {
            z16 = false;
        }
        this.f280336f = z16;
        this.f280337g = z16 ? c16 : c17;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f280336f;
    }
}
