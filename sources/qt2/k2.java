package qt2;

/* loaded from: classes10.dex */
public class k2 implements ct2.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f339889a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ zy0.c f339890b;

    public k2(s2 s2Var, int i16, zy0.c cVar) {
        this.f339889a = i16;
        this.f339890b = cVar;
    }

    public void a(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageAdapter", "isSelectLive: %b position: %d", Boolean.valueOf(z16), Integer.valueOf(this.f339889a));
        zy0.c cVar = this.f339890b;
        if (z16) {
            at2.n nVar = at2.m.f9124a;
            nVar.D.a(3);
            nVar.D.a(2);
            ((zy0.b) cVar).c();
            return;
        }
        at2.n nVar2 = at2.m.f9124a;
        nVar2.D.a(4);
        nVar2.D.a(1);
        ((zy0.b) cVar).b();
    }
}
