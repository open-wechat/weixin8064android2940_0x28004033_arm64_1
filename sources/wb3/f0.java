package wb3;

import bv4.n0;

/* loaded from: classes9.dex */
public final class f0 implements at4.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f390342d;

    public f0(g0 g0Var) {
        this.f390342d = g0Var;
    }

    @Override // at4.a
    public void onChanged(Object obj) {
        eh0.a event = (eh0.a) obj;
        kotlin.jvm.internal.o.g(event, "event");
        eh0.b bVar = eh0.b.f221307m;
        eh0.b bVar2 = event.f221299a;
        g0 g0Var = this.f390342d;
        if (bVar2 == bVar) {
            g0Var.getClass();
        }
        ft4.f fVarMa = ((v) ((f60.v) n0.c(f60.v.class))).ma();
        if (fVarMa != null) {
            fVarMa.l3(g0Var, e0.f390340d);
            fVarMa.v(new g60.e(event));
        }
    }
}
