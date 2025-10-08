package pr3;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.webview.ui.tools.widget.y1;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;

/* loaded from: classes4.dex */
public final class i extends f1 {

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f330271q;

    /* renamed from: r, reason: collision with root package name */
    public final os3.a f330272r;

    /* renamed from: s, reason: collision with root package name */
    public y1 f330273s;

    /* renamed from: t, reason: collision with root package name */
    public final oh5.g f330274t;

    public i(View view, mt3.y yVar) {
        super(view, yVar);
        this.f330271q = oh5.h.a(new f(view));
        this.f330272r = new os3.a(j());
        this.f330274t = oh5.h.a(new g(view));
    }

    @Override // pr3.f1
    public void a(ct3.a contentSizeAttr, Intent intent) {
        Context context;
        RoundedCornerFrameLayout roundedCornerFrameLayoutF;
        SnsMethodCalculate.markStartTimeMs("configHalfScreenContainer", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenH5Helper");
        kotlin.jvm.internal.o.g(contentSizeAttr, "contentSizeAttr");
        kotlin.jvm.internal.o.g(intent, "intent");
        if (g() == null) {
            SnsMethodCalculate.markEndTimeMs("configHalfScreenContainer", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenH5Helper");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("setInitVisibleHalfScreenHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$ContentSizeAttr");
        contentSizeAttr.f205895g = (int) Math.ceil((contentSizeAttr.d() - contentSizeAttr.g()) + contentSizeAttr.b());
        SnsMethodCalculate.markEndTimeMs("setInitVisibleHalfScreenHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$ContentSizeAttr");
        SnsMethodCalculate.markStartTimeMs("resizeLoadingLayoutParams", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenH5Helper");
        ProgressBar progressBarJ = j();
        if (progressBarJ != null) {
            progressBarJ.setVisibility(0);
        }
        ProgressBar progressBarJ2 = j();
        ViewGroup.LayoutParams layoutParams = progressBarJ2 != null ? progressBarJ2.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            int iC = contentSizeAttr.c();
            SnsMethodCalculate.markStartTimeMs("getLoadingSize", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenH5Helper");
            int iIntValue = ((Number) ((oh5.n) this.f330274t).getValue()).intValue();
            SnsMethodCalculate.markEndTimeMs("getLoadingSize", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenH5Helper");
            marginLayoutParams.topMargin = (iC - iIntValue) / 2;
        }
        SnsMethodCalculate.markEndTimeMs("resizeLoadingLayoutParams", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenH5Helper");
        int iA = contentSizeAttr.a(g().a());
        FrameLayout frameLayoutC = c();
        ViewGroup.LayoutParams layoutParams2 = frameLayoutC != null ? frameLayoutC.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        if (marginLayoutParams2 != null) {
            marginLayoutParams2.height = iA;
        }
        if (marginLayoutParams2 != null) {
            marginLayoutParams2.topMargin = 0;
        }
        FrameLayout frameLayoutE = e();
        ViewGroup.LayoutParams layoutParams3 = frameLayoutE != null ? frameLayoutE.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
        if (marginLayoutParams3 != null) {
            marginLayoutParams3.height = iA;
        }
        View viewH = h();
        if (viewH != null && (context = viewH.getContext()) != null && (roundedCornerFrameLayoutF = f()) != null) {
            roundedCornerFrameLayoutF.setBackgroundColor(context.getResources().getColor(R.color.f35443ae0));
        }
        super.a(contentSizeAttr, intent);
        SnsMethodCalculate.markEndTimeMs("configHalfScreenContainer", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenH5Helper");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x009a  */
    @Override // pr3.f1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(android.content.Intent r35) {
        /*
            Method dump skipped, instructions count: 366
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: pr3.i.b(android.content.Intent):void");
    }

    @Override // pr3.f1
    public int i(ct3.a contentSizeAttr) {
        SnsMethodCalculate.markStartTimeMs("getTopContainerMaxHeight", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenH5Helper");
        kotlin.jvm.internal.o.g(contentSizeAttr, "contentSizeAttr");
        if (g() == null) {
            SnsMethodCalculate.markEndTimeMs("getTopContainerMaxHeight", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenH5Helper");
            return 0;
        }
        int iD = contentSizeAttr.d();
        mt3.y yVarG = g();
        yVarG.getClass();
        SnsMethodCalculate.markStartTimeMs("getHalfScreenMinHeightPercent", "com.tencent.mm.plugin.sns.ad.model.AdHalfScreenParameter");
        int i16 = yVarG.f306876p;
        SnsMethodCalculate.markEndTimeMs("getHalfScreenMinHeightPercent", "com.tencent.mm.plugin.sns.ad.model.AdHalfScreenParameter");
        int i17 = (iD * (100 - i16)) / 100;
        SnsMethodCalculate.markEndTimeMs("getTopContainerMaxHeight", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenH5Helper");
        return i17;
    }

    public final ProgressBar j() {
        SnsMethodCalculate.markStartTimeMs("getLoading", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenH5Helper");
        ProgressBar progressBar = (ProgressBar) this.f330271q.getValue();
        SnsMethodCalculate.markEndTimeMs("getLoading", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenH5Helper");
        return progressBar;
    }
}
