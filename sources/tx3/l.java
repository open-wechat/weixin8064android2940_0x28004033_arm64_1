package tx3;

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class l implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f368025d;

    public l(m mVar) {
        this.f368025d = mVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        SnsMethodCalculate.markStartTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment$7$1");
        m mVar = this.f368025d;
        if (q.a(ContentFragment.P(mVar.f368026d)).getHeight() > 0) {
            ContentFragment contentFragment = mVar.f368026d;
            q.a(ContentFragment.P(contentFragment)).getViewTreeObserver().removeOnPreDrawListener(this);
            int height = q.a(ContentFragment.P(contentFragment)).getHeight();
            SnsMethodCalculate.markStartTimeMs("access$1602", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
            contentFragment.G = height;
            SnsMethodCalculate.markEndTimeMs("access$1602", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
            SnsMethodCalculate.markStartTimeMs("access$1600", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
            int i16 = contentFragment.G;
            SnsMethodCalculate.markEndTimeMs("access$1600", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
            if (i16 < ContentFragment.S(contentFragment)) {
                int iS = ContentFragment.S(contentFragment);
                SnsMethodCalculate.markStartTimeMs("access$1602", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
                contentFragment.G = iS;
                SnsMethodCalculate.markEndTimeMs("access$1602", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ContentFragment.P(contentFragment).f368030b.getLayoutParams();
            SnsMethodCalculate.markStartTimeMs("access$1600", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
            int i17 = contentFragment.G;
            SnsMethodCalculate.markEndTimeMs("access$1600", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
            layoutParams.height = i17;
            ContentFragment.P(contentFragment).f368030b.setLayoutParams(layoutParams);
            m2.j("ContentFragment", "set bgIV height " + q.a(ContentFragment.P(contentFragment)).getHeight() + ", count " + q.a(ContentFragment.P(contentFragment)).getChildCount(), null);
            for (int i18 = 0; i18 < q.a(ContentFragment.P(contentFragment)).getChildCount(); i18++) {
                Object tag = q.a(ContentFragment.P(contentFragment)).getChildAt(i18).getTag();
                if (tag instanceof a2) {
                    ((a2) tag).I();
                }
            }
            q.a(ContentFragment.P(contentFragment)).removeAllViews();
            q.a(ContentFragment.P(contentFragment)).setVisibility(8);
        }
        SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment$7$1");
        return true;
    }
}
