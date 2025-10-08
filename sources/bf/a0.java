package bf;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class a0 implements v21.a {

    /* renamed from: a */
    public final /* synthetic */ o0 f14850a;

    /* renamed from: b */
    public final /* synthetic */ int f14851b;

    public a0(o0 o0Var, int i16) {
        this.f14850a = o0Var;
        this.f14851b = i16;
    }

    @Override // v21.a
    public void a(w21.e eVar) {
        StringBuilder sb6 = new StringBuilder("stop fail before play new");
        sb6.append(eVar != null ? Integer.valueOf(eVar.f388634c) : "");
        m2.e("MicroMsg.MediaCastController", sb6.toString(), null);
    }

    @Override // v21.a
    public void b(w21.e response) {
        kotlin.jvm.internal.o.g(response, "response");
        m2.j("MicroMsg.MediaCastController", "playNew: stop success", null);
        o0 o0Var = this.f14850a;
        o0Var.f14945e.c().f360321e.f360333a = t21.j.Stopped;
        o0Var.f14945e.c().d(((o1) o0Var.f14941a).f14959h, new z(o0Var, this.f14851b));
    }
}
