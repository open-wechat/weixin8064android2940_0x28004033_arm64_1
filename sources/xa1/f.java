package xa1;

import android.content.DialogInterface;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.openmaterial.ui.hybrid.HybridOpenMaterialView;
import com.tencent.mm.ui.widget.MMWebView;

/* loaded from: classes6.dex */
public final class f implements DialogInterface.OnShowListener {

    /* renamed from: d */
    public final /* synthetic */ g f421817d;

    public f(g gVar) {
        this.f421817d = gVar;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        HybridOpenMaterialView hybridOpenMaterialView = this.f421817d.f421818f;
        hybridOpenMaterialView.D = true;
        float f16 = hybridOpenMaterialView.f81236i ? hybridOpenMaterialView.f81240p : hybridOpenMaterialView.f81241q;
        MMWebView mMWebView = hybridOpenMaterialView.f81234g;
        if (mMWebView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) mMWebView.getLayoutParams();
            if (-1 != layoutParams.width || -1 != layoutParams.height) {
                layoutParams.width = -1;
                layoutParams.height = -1;
                hybridOpenMaterialView.f81234g.setLayoutParams(layoutParams);
            }
            hybridOpenMaterialView.f81234g.setBackgroundColor(hybridOpenMaterialView.getResources().getColor(R.color.b));
        }
        float f17 = hybridOpenMaterialView.f81239o;
        LinearLayout linearLayout = hybridOpenMaterialView.f81231d;
        linearLayout.setTranslationY(f17);
        linearLayout.animate().translationY(f16).setDuration(200L).setInterpolator(new DecelerateInterpolator()).setUpdateListener(new o(hybridOpenMaterialView)).setListener(new n(hybridOpenMaterialView)).start();
    }
}
