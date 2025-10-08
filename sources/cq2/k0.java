package cq2;

/* loaded from: classes10.dex */
public class k0 implements dq2.b {

    /* renamed from: a */
    public final /* synthetic */ fq2.c f205325a;

    /* renamed from: b */
    public final /* synthetic */ l0 f205326b;

    public k0(l0 l0Var, fq2.c cVar) {
        this.f205326b = l0Var;
        this.f205325a = cVar;
    }

    @Override // dq2.b
    public void a(dq2.c cVar) {
        int i16 = cVar.f215465a;
        if (i16 == 0) {
            String str = cVar.f215467c;
            l0 l0Var = this.f205326b;
            l0Var.f205331e = str;
            l0Var.f205332f = cVar.f215468d;
        }
        this.f205325a.a(i16, cVar.f215466b, -1, -1);
    }
}
