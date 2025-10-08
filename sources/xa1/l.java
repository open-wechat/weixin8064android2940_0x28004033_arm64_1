package xa1;

import android.view.ViewTreeObserver;
import com.tencent.mm.plugin.appbrand.openmaterial.ui.hybrid.HybridOpenMaterialView;

/* loaded from: classes6.dex */
public class l implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HybridOpenMaterialView f421824d;

    public l(HybridOpenMaterialView hybridOpenMaterialView) {
        this.f421824d = hybridOpenMaterialView;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        HybridOpenMaterialView hybridOpenMaterialView = this.f421824d;
        hybridOpenMaterialView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        HybridOpenMaterialView.a(hybridOpenMaterialView);
    }
}
