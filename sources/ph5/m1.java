package ph5;

/* loaded from: classes12.dex */
public final class m1 extends c {

    /* renamed from: f */
    public int f327417f;

    /* renamed from: g */
    public int f327418g;

    /* renamed from: h */
    public final /* synthetic */ n1 f327419h;

    public m1(n1 n1Var) {
        this.f327419h = n1Var;
        this.f327417f = n1Var.d();
        this.f327418g = n1Var.f327422g;
    }

    @Override // ph5.c
    public void b() {
        int i16 = this.f327417f;
        if (i16 == 0) {
            this.f327393d = 2;
            return;
        }
        n1 n1Var = this.f327419h;
        Object[] objArr = n1Var.f327420e;
        int i17 = this.f327418g;
        this.f327394e = objArr[i17];
        this.f327393d = 1;
        this.f327418g = (i17 + 1) % n1Var.f327421f;
        this.f327417f = i16 - 1;
    }
}
