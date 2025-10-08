package dk1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.brandservice.ui.base.BrandServiceSortView;
import com.tencent.mm.plugin.report.service.g0;
import tw4.e1;

/* loaded from: classes7.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BrandServiceSortView f212078d;

    public c(BrandServiceSortView brandServiceSortView) {
        this.f212078d = brandServiceSortView;
    }

    @Override // java.lang.Runnable
    public void run() {
        BrandServiceSortView brandServiceSortView = this.f212078d;
        if (brandServiceSortView.B) {
            g0.INSTANCE.idkeyStat(1378L, 8L, 1L, false);
            brandServiceSortView.B = false;
            brandServiceSortView.A = e1.P(brandServiceSortView.getContext(), null, brandServiceSortView.getContext().getString(R.string.f46576zq), true, true, null);
        }
    }
}
