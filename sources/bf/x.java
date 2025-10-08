package bf;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class x implements v21.a {

    /* renamed from: a */
    public final /* synthetic */ o0 f15003a;

    /* renamed from: b */
    public final /* synthetic */ int f15004b;

    public x(o0 o0Var, int i16) {
        this.f15003a = o0Var;
        this.f15004b = i16;
    }

    @Override // v21.a
    public void a(w21.e eVar) {
        m2.e("MicroMsg.MediaCastController", "play fail", null);
        n nVar = n.f14935m;
        o0 o0Var = this.f15003a;
        o0.a(o0Var, new m(nVar, o0Var.f14951k));
    }

    @Override // v21.a
    public void b(w21.e response) {
        kotlin.jvm.internal.o.g(response, "response");
        o0 o0Var = this.f15003a;
        m2.j("MicroMsg.MediaCastController", "play success, url = [%s]", ((o1) o0Var.f14941a).f14959h);
        int i16 = this.f15004b;
        if (i16 <= 0) {
            return;
        }
        o0Var.f14952l = new b0(o0Var, i16);
    }
}
