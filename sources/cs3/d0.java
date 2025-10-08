package cs3;

import com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.ScrollableFrameLayout;
import com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ bs3.b f205755d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e0 f205756e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(bs3.b bVar, e0 e0Var) {
        super(0);
        this.f205755d = bVar;
        this.f205756e = e0Var;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.HalfScreenExpandToTop$doAction$1");
        e0 e0Var = this.f205756e;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.HalfScreenExpandToTop$doAction$1");
        try {
            HalfScreenVangoghPageUI halfScreenVangoghPageUI = (HalfScreenVangoghPageUI) this.f205755d.a();
            halfScreenVangoghPageUI.getClass();
            SnsMethodCalculate.markStartTimeMs("expandToTop", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
            ScrollableFrameLayout scrollableFrameLayout = halfScreenVangoghPageUI.f153460g;
            if (scrollableFrameLayout != null) {
                scrollableFrameLayout.n();
            }
            SnsMethodCalculate.markEndTimeMs("expandToTop", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI");
            SnsMethodCalculate.markStartTimeMs("access$makeReturnOK", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.HalfScreenExpandToTop");
            JSONObject jSONObjectL = e0Var.l();
            SnsMethodCalculate.markEndTimeMs("access$makeReturnOK", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.HalfScreenExpandToTop");
            e0Var.b(jSONObjectL);
        } catch (Throwable th6) {
            pw3.p.c("SnsAdJs.HalfScreenExpandToTop failed", th6);
            e0Var.b(e0Var.g("SnsAdJs.HalfScreenExpandToTop failed: " + th6.getMessage()));
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.HalfScreenExpandToTop$doAction$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.HalfScreenExpandToTop$doAction$1");
        return f0Var;
    }
}
