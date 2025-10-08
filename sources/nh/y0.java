package nh;

/* loaded from: classes11.dex */
public class y0 extends com.tencent.matrix.lifecycle.g {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w0 f311439b;

    public y0(w0 w0Var) {
        this.f311439b = w0Var;
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void a() {
        xg.f0 f0Var = this.f311439b.f436319k;
        if (f0Var != null) {
            f0Var.f423266f.post(new y0$$a(this, 2));
        }
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void b() {
        xg.f0 f0Var = this.f311439b.f436319k;
        if (f0Var != null) {
            f0Var.f423266f.post(new y0$$a(this, 1));
        }
    }
}
