package androidx.recyclerview.widget;

/* loaded from: classes14.dex */
public class k0 extends t2 {

    /* renamed from: d */
    public final /* synthetic */ n0 f7806d;

    public k0(n0 n0Var) {
        this.f7806d = n0Var;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        int iComputeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
        int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
        n0 n0Var = this.f7806d;
        int iComputeVerticalScrollRange = n0Var.f7854y.computeVerticalScrollRange();
        int i18 = n0Var.f7853x;
        int i19 = iComputeVerticalScrollRange - i18;
        int i26 = n0Var.f7836d;
        n0Var.f7855z = i19 > 0 && i18 >= i26;
        int iComputeHorizontalScrollRange = n0Var.f7854y.computeHorizontalScrollRange();
        int i27 = n0Var.f7852w;
        boolean z16 = iComputeHorizontalScrollRange - i27 > 0 && i27 >= i26;
        n0Var.A = z16;
        boolean z17 = n0Var.f7855z;
        if (!z17 && !z16) {
            if (n0Var.B != 0) {
                n0Var.j(0);
                return;
            }
            return;
        }
        if (z17) {
            float f16 = i18;
            n0Var.f7847r = (int) ((f16 * (iComputeVerticalScrollOffset + (f16 / 2.0f))) / iComputeVerticalScrollRange);
            n0Var.f7846q = Math.min(i18, (i18 * i18) / iComputeVerticalScrollRange);
        }
        if (n0Var.A) {
            float f17 = iComputeHorizontalScrollOffset;
            float f18 = i27;
            n0Var.f7850u = (int) ((f18 * (f17 + (f18 / 2.0f))) / iComputeHorizontalScrollRange);
            n0Var.f7849t = Math.min(i27, (i27 * i27) / iComputeHorizontalScrollRange);
        }
        int i28 = n0Var.B;
        if (i28 == 0 || i28 == 1) {
            n0Var.j(1);
        }
    }
}
