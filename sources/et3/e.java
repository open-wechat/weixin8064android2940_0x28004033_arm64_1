package et3;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes4.dex */
public class e extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public int f223904d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f223905e;

    /* renamed from: f, reason: collision with root package name */
    public String f223906f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f223907g;

    /* renamed from: h, reason: collision with root package name */
    public int f223908h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f223909i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f223910m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f223904d = -1;
        this.f223906f = "";
        this.f223909i = oh5.h.a(new d(this));
        this.f223910m = oh5.h.a(new c(this));
    }

    public final boolean B3() {
        SnsMethodCalculate.markStartTimeMs("getCanScrollToTop", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdBaseGeneralPageUIC");
        boolean z16 = this.f223907g;
        SnsMethodCalculate.markEndTimeMs("getCanScrollToTop", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdBaseGeneralPageUIC");
        return z16;
    }

    public final View C3() {
        SnsMethodCalculate.markStartTimeMs("getRoot", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdBaseGeneralPageUIC");
        Object value = ((oh5.n) this.f223909i).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        View view = (View) value;
        SnsMethodCalculate.markEndTimeMs("getRoot", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdBaseGeneralPageUIC");
        return view;
    }

    public final boolean D3() {
        SnsMethodCalculate.markStartTimeMs("isHalfScreen", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdBaseGeneralPageUIC");
        boolean z16 = this.f223905e;
        SnsMethodCalculate.markEndTimeMs("isHalfScreen", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdBaseGeneralPageUIC");
        return z16;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdBaseGeneralPageUIC");
        this.f223904d = getIntent().getIntExtra("click_action_type", -1);
        String stringExtra = getIntent().getStringExtra("ad_uxInfo");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f223906f = stringExtra;
        boolean z16 = false;
        this.f223908h = getIntent().getIntExtra("ad_source", 0);
        boolean z17 = getIntent().getIntExtra(ConstantsKinda.INTENT_LITEAPP_IS_HALF_SCREEN, 0) == 1;
        this.f223905e = z17;
        if (z17 && getIntent().getIntExtra("scroll_to_top", 0) == 1) {
            z16 = true;
        }
        this.f223907g = z16;
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdBaseGeneralPageUIC");
    }
}
