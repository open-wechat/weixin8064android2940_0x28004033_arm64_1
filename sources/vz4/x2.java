package vz4;

/* loaded from: classes7.dex */
public class x2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c3 f387792d;

    public x2(v2 v2Var, c3 c3Var) {
        this.f387792d = c3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        c3 c3Var = this.f387792d;
        ju0.v viewModel = c3Var.f387620b.getViewModel();
        viewModel.f284285r.a(false);
        c3Var.f387620b.setViewModel(viewModel);
    }
}
