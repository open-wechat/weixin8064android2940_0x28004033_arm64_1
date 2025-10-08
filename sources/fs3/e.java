package fs3;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public final SnsAdNativeLandingPagesUI f233168a;

    /* renamed from: b, reason: collision with root package name */
    public View f233169b;

    /* renamed from: c, reason: collision with root package name */
    public TextView f233170c;

    public e(SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI) {
        this.f233168a = snsAdNativeLandingPagesUI;
    }

    public static /* synthetic */ View a(e eVar) {
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.landingpage.AdLandingPageLoadingHelper");
        View view = eVar.f233169b;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.landingpage.AdLandingPageLoadingHelper");
        return view;
    }
}
