package gt0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class a implements k2.a {

    /* renamed from: d, reason: collision with root package name */
    public final boolean f255638d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f255639e;

    public a(boolean z16, boolean z17) {
        this.f255638d = z16;
        this.f255639e = z17;
    }

    @Override // k2.a
    public Object a(long j16, long j17, Continuation continuation) {
        return new i3.w(i3.x.a(this.f255638d ? i3.w.b(j17) : 0.0f, this.f255639e ? i3.w.c(j17) : 0.0f));
    }

    @Override // k2.a
    public long b(long j16, long j17, int i16) {
        if (i16 == 2) {
            return z1.f.a(this.f255638d ? z1.e.c(j17) : 0.0f, this.f255639e ? z1.e.d(j17) : 0.0f);
        }
        int i17 = z1.e.f441010e;
        return z1.e.f441007b;
    }

    @Override // k2.a
    public Object c(long j16, Continuation continuation) {
        return new i3.w(i3.w.f266520b);
    }

    @Override // k2.a
    public long d(long j16, int i16) {
        return z1.e.f441007b;
    }
}
