package a1;

/* loaded from: classes12.dex */
public final class j1 {

    /* renamed from: a, reason: collision with root package name */
    public final s f234a;

    /* renamed from: b, reason: collision with root package name */
    public final androidx.compose.foundation.lazy.layout.r f235b;

    /* renamed from: c, reason: collision with root package name */
    public final t1 f236c;

    /* renamed from: d, reason: collision with root package name */
    public final long f237d;

    public j1(long j16, boolean z16, s sVar, androidx.compose.foundation.lazy.layout.r rVar, t1 t1Var, kotlin.jvm.internal.i iVar) {
        this.f234a = sVar;
        this.f235b = rVar;
        this.f236c = t1Var;
        this.f237d = i3.d.b(0, z16 ? i3.c.h(j16) : Integer.MAX_VALUE, 0, z16 ? Integer.MAX_VALUE : i3.c.g(j16), 5, null);
    }

    public final i1 a(int i16) {
        Object objC = ((u) this.f234a).c(i16);
        o2.m1[] m1VarArrB = ((androidx.compose.foundation.lazy.layout.s) this.f235b).b(i16, this.f237d);
        e0 e0Var = (e0) this.f236c;
        e0Var.getClass();
        return new i1(i16, m1VarArrB, e0Var.f171f, e0Var.f172g, e0Var.f173h, ((androidx.compose.foundation.lazy.layout.s) e0Var.f168c).getLayoutDirection(), e0Var.f174i, e0Var.f175j, e0Var.f176k, e0Var.f177l, i16 == e0Var.f166a + (-1) ? 0 : e0Var.f167b, i3.n.a(e0Var.f169d, e0Var.f170e), objC, null);
    }
}
