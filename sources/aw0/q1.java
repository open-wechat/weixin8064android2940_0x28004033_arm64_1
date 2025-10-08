package aw0;

/* loaded from: classes7.dex */
public class q1 implements com.tencent.mm.modelimage.d0 {

    /* renamed from: a */
    public final /* synthetic */ dm.g f9910a;

    /* renamed from: b */
    public final /* synthetic */ r1 f9911b;

    public q1(r1 r1Var, dm.g gVar) {
        this.f9911b = r1Var;
        this.f9910a = gVar;
    }

    @Override // com.tencent.mm.modelimage.d0
    public void a(int i16, int i17) {
        r1 r1Var = this.f9911b;
        if (i16 != 4 || i17 != 102) {
            p1 p1Var = r1Var.f9918d;
            dm.g gVar = p1Var.f9896t;
            if (gVar != null) {
                p1Var.M(gVar);
            } else {
                p1Var.M(this.f9910a);
            }
        }
        r1Var.f9918d.f9889m.a(i16, i17);
    }
}
