package j61;

/* loaded from: classes8.dex */
public class c1 extends qe1.w {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.c0 f277485a;

    /* renamed from: b */
    public final /* synthetic */ int f277486b;

    /* renamed from: c */
    public final /* synthetic */ f1 f277487c;

    public c1(f1 f1Var, com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var, int i16) {
        this.f277487c = f1Var;
        this.f277485a = c0Var;
        this.f277486b = i16;
    }

    @Override // qe1.w
    public void a(String str, qe1.y yVar) {
        super.a(str, yVar);
        this.f277485a.a(this.f277486b, this.f277487c.o("fail iconPath not found"));
    }
}
