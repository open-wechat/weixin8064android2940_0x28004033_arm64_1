package dk1;

import com.tencent.mm.plugin.brandservice.ui.base.BrandServiceSortView;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes7.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BrandServiceSortView f212079d;

    public d(BrandServiceSortView brandServiceSortView) {
        this.f212079d = brandServiceSortView;
    }

    @Override // java.lang.Runnable
    public void run() {
        BrandServiceSortView brandServiceSortView = this.f212079d;
        if (brandServiceSortView.getMode() == 1) {
            brandServiceSortView.setMode(0);
            brandServiceSortView.e(BrandServiceSortView.g(brandServiceSortView, brandServiceSortView.f88613t.a(brandServiceSortView.f88614u)));
            brandServiceSortView.setMode(1);
        } else {
            brandServiceSortView.e(BrandServiceSortView.g(brandServiceSortView, brandServiceSortView.f88613t.a(brandServiceSortView.f88614u)));
        }
        BrandServiceSortView.h(brandServiceSortView);
        brandServiceSortView.B = false;
        r3 r3Var = brandServiceSortView.A;
        if (r3Var == null || !r3Var.isShowing()) {
            return;
        }
        brandServiceSortView.A.dismiss();
        brandServiceSortView.A.setCancelMessage(null);
        brandServiceSortView.A.setDismissMessage(null);
    }
}
