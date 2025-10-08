package bf;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class y implements v21.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o0 f15009a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f15010b;

    public y(o0 o0Var, int i16) {
        this.f15009a = o0Var;
        this.f15010b = i16;
    }

    @Override // v21.a
    public void a(w21.e eVar) {
        StringBuilder sb6 = new StringBuilder("play new fail");
        sb6.append(eVar != null ? Integer.valueOf(eVar.f388634c) : "");
        m2.e("MicroMsg.MediaCastController", sb6.toString(), null);
        n nVar = n.f14935m;
        o0 o0Var = this.f15009a;
        o0.a(o0Var, new m(nVar, o0Var.f14951k));
    }

    @Override // v21.a
    public void b(w21.e response) {
        kotlin.jvm.internal.o.g(response, "response");
        m2.j("MicroMsg.MediaCastController", "play new success", null);
        o0 o0Var = this.f15009a;
        o0Var.f14945e.c().f360324h = o0Var.f14950j;
        c1 c1Var = o0Var.f14945e;
        c1Var.c().f360321e.f360333a = t21.j.Playing;
        c1Var.c().f();
        c1Var.c().g();
        int i16 = this.f15010b;
        if (i16 <= 0) {
            return;
        }
        o0Var.f14952l = new b0(o0Var, i16);
    }
}
