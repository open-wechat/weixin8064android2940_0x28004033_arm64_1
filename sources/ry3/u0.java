package ry3;

import android.view.animation.AlphaAnimation;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class u0 implements wx3.c0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v0 f350790a;

    public u0(v0 v0Var) {
        this.f350790a = v0Var;
    }

    @Override // wx3.c0
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onTouchBegin", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem$3");
        SnsMethodCalculate.markEndTimeMs("onTouchBegin", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem$3");
    }

    @Override // wx3.c0
    public void b() {
        SnsMethodCalculate.markStartTimeMs("onAngleChange", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem$3");
        SnsMethodCalculate.markEndTimeMs("onAngleChange", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem$3");
    }

    @Override // wx3.c0
    public void c() {
        SnsMethodCalculate.markStartTimeMs(w71.q.NAME, "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem$3");
        SnsMethodCalculate.markStartTimeMs("access$208", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem");
        this.f350790a.E++;
        SnsMethodCalculate.markEndTimeMs("access$208", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem");
        SnsMethodCalculate.markEndTimeMs(w71.q.NAME, "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem$3");
    }

    @Override // wx3.c0
    public void d(String str) {
        SnsMethodCalculate.markStartTimeMs("onUpdateImage", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem$3");
        v0 v0Var = this.f350790a;
        if (v0.l(v0Var).getVisibility() == 0) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            alphaAnimation.setDuration(350L);
            alphaAnimation.setAnimationListener(new s0(this));
            m2.j("MicroMsg.SphereImageView.SphereCardAdDetailItem", "do maskImage anim", null);
            v0.l(v0Var).startAnimation(alphaAnimation);
        }
        if (v0.n(v0Var) == null || wx3.v.c(v0.n(v0Var).f156361g, "scene_timeline")) {
            v0Var.f350808x.setSensorEnabled(true);
            v0Var.f350808x.setTouchEnabled(true);
        } else {
            m2.j("MicroMsg.SphereImageView.SphereCardAdDetailItem", "disable touch before shot", null);
            v0Var.f350808x.setTouchEnabled(false);
            v0Var.f350808x.k();
            v0Var.f350808x.d();
            x3.i(new t0(this, str), 800L);
        }
        if (v0.m(v0Var).getVisibility() == 0) {
            v0.m(v0Var).setVisibility(8);
            m2.j("MicroMsg.SphereImageView.SphereCardAdDetailItem", "hide progressView", null);
        }
        SnsMethodCalculate.markEndTimeMs("onUpdateImage", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem$3");
    }

    @Override // wx3.c0
    public void onDetachedFromWindow() throws JSONException, UnsupportedEncodingException {
        SnsMethodCalculate.markStartTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem$3");
        StringBuilder sb6 = new StringBuilder("onDetachedFromWindow, hash=");
        v0 v0Var = this.f350790a;
        sb6.append(v0Var.f350808x.hashCode());
        m2.j("MicroMsg.SphereImageView.SphereCardAdDetailItem", sb6.toString(), null);
        try {
            JSONObject jSONObject = new JSONObject();
            SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem");
            int i16 = v0Var.E;
            SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem");
            jSONObject.put("panCount", i16);
            jSONObject.put("type", 1);
            String strEncode = URLEncoder.encode(jSONObject.toString(), rv.f32703b);
            String aid = v0Var.f350792e.getAid();
            if (aid == null) {
                aid = "";
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(17539, v0Var.f350792e.getTimeLine().Id, aid, v0Var.f350792e.getAdInfo().uxInfo, 2, strEncode);
            m2.j("MicroMsg.SphereImageView.SphereCardAdDetailItem", "KVReport, id=17539, touchCount=" + strEncode, null);
        } catch (Exception e16) {
            m2.e("MicroMsg.SphereImageView.SphereCardAdDetailItem", "kvStat exp:" + e16.toString(), null);
        }
        SnsMethodCalculate.markStartTimeMs("access$202", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem");
        v0Var.E = 0;
        SnsMethodCalculate.markEndTimeMs("access$202", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem");
        SnsMethodCalculate.markStartTimeMs("access$402", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem");
        v0Var.D = null;
        SnsMethodCalculate.markEndTimeMs("access$402", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem");
        SnsMethodCalculate.markEndTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem$3");
    }
}
