package wd1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class h0 implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i0 f390660a;

    public h0(i0 i0Var) {
        this.f390660a = i0Var;
    }

    @Override // i40.f0
    public void fail() {
        StringBuilder sb6 = new StringBuilder("openGameLiteApp fail, ");
        i0 i0Var = this.f390660a;
        sb6.append(i0Var.f390671e.f410447i);
        m2.j("MicroMsg.AppBrand.Evaluate.AppBrandEvaluateDialogHelper", sb6.toString(), null);
        i0Var.f390673g.a();
        i0Var.f390672f.run();
    }

    @Override // i40.f0
    public void success() {
        StringBuilder sb6 = new StringBuilder("openGameLiteApp success, ");
        i0 i0Var = this.f390660a;
        sb6.append(i0Var.f390671e.f410447i);
        m2.j("MicroMsg.AppBrand.Evaluate.AppBrandEvaluateDialogHelper", sb6.toString(), null);
        i0Var.f390673g.a();
        i0Var.f390672f.run();
    }
}
