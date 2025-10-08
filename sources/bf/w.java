package bf;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class w implements v21.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o0 f14999a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.l f15000b;

    public w(o0 o0Var, di5.l lVar) {
        this.f14999a = o0Var;
        this.f15000b = lVar;
    }

    @Override // v21.a
    public void a(w21.e eVar) {
        StringBuilder sb6 = new StringBuilder("pause fail");
        sb6.append(eVar != null ? Integer.valueOf(eVar.f388634c) : "");
        m2.e("MicroMsg.MediaCastController", sb6.toString(), null);
        this.f15000b.invoke(new h2(false));
    }

    @Override // v21.a
    public void b(w21.e response) {
        kotlin.jvm.internal.o.g(response, "response");
        m2.j("MicroMsg.MediaCastController", "pause success", null);
        this.f14999a.f14945e.c().f360321e.f360333a = t21.j.Paused;
        this.f15000b.invoke(new h2(true));
    }
}
