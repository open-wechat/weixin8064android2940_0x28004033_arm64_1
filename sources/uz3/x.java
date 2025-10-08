package uz3;

import android.view.animation.AlphaAnimation;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.item.r0;
import com.tencent.mm.plugin.sns.ui.item.s0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class x implements wx3.c0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s0 f377161a;

    public x(s0 s0Var) {
        this.f377161a = s0Var;
    }

    @Override // wx3.c0
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onTouchBegin", "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem$3");
        SnsMethodCalculate.markEndTimeMs("onTouchBegin", "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem$3");
    }

    @Override // wx3.c0
    public void b() {
        SnsMethodCalculate.markStartTimeMs("onAngleChange", "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem$3");
        SnsMethodCalculate.markEndTimeMs("onAngleChange", "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem$3");
    }

    @Override // wx3.c0
    public void c() {
        SnsMethodCalculate.markStartTimeMs(w71.q.NAME, "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem$3");
        SnsMethodCalculate.markStartTimeMs("access$008", "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem");
        this.f377161a.A++;
        SnsMethodCalculate.markEndTimeMs("access$008", "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem");
        SnsMethodCalculate.markEndTimeMs(w71.q.NAME, "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem$3");
    }

    @Override // wx3.c0
    public void d(String str) {
        SnsMethodCalculate.markStartTimeMs("onUpdateImage", "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem$3");
        s0 s0Var = this.f377161a;
        com.tencent.mm.plugin.sns.storage.p pVar = s0Var.f159505u;
        String str2 = pVar != null ? pVar.f156361g : "";
        if (str != null && !str.equals(str2)) {
            m2.e("MicroMsg.SphereImageView.SphereCardAdTimeLineItem", "onUpdateImage, url != CardInfo.sphereImageUrl, url=" + str + ", info.url=" + str2, null);
            SnsMethodCalculate.markEndTimeMs("onUpdateImage", "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem$3");
            return;
        }
        r0 r0Var = s0Var.f159506v;
        if (r0Var == null) {
            m2.e("MicroMsg.SphereImageView.SphereCardAdTimeLineItem", "onUpdateImage, viewHolder==null", null);
            SnsMethodCalculate.markEndTimeMs("onUpdateImage", "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem$3");
            return;
        }
        m2.j("MicroMsg.SphereImageView.SphereCardAdTimeLineItem", "onUpdateImage, isFirstUpdateImage=" + s0Var.f159507w + ", visiable=" + r0Var.Q0.getVisibility(), null);
        if (s0Var.f159507w) {
            if (r0Var.Q0.getVisibility() == 0) {
                AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                alphaAnimation.setDuration(350L);
                alphaAnimation.setAnimationListener(new v(this, r0Var));
                m2.j("MicroMsg.SphereImageView.SphereCardAdTimeLineItem", "do maskImage anim", null);
                r0Var.Q0.startAnimation(alphaAnimation);
            }
            com.tencent.mm.plugin.sns.storage.p pVar2 = s0Var.f159505u;
            if (pVar2 == null || wx3.v.c(pVar2.f156361g, "scene_timeline")) {
                m2.j("MicroMsg.SphereImageView.SphereCardAdTimeLineItem", "don't need shot, enable sensor, isInLowPriority=" + s0Var.D, null);
                if (!s0Var.D) {
                    r0Var.K0.setSensorEnabled(true);
                }
                s0Var.f159507w = false;
            } else {
                m2.j("MicroMsg.SphereImageView.SphereCardAdTimeLineItem", "disable touch before shot", null);
                r0Var.K0.setTouchEnabled(false);
                r0Var.K0.k();
                r0Var.K0.d();
                s0Var.f159510z.postDelayed(new w(this, str, r0Var), 800L);
            }
        }
        if (r0Var.R0.getVisibility() == 0) {
            m2.j("MicroMsg.SphereImageView.SphereCardAdTimeLineItem", "hide progressView", null);
            r0Var.R0.setVisibility(8);
        }
        SnsMethodCalculate.markEndTimeMs("onUpdateImage", "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem$3");
    }

    @Override // wx3.c0
    public void onDetachedFromWindow() throws JSONException, UnsupportedEncodingException {
        SnsMethodCalculate.markStartTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem$3");
        m2.j("MicroMsg.SphereImageView.SphereCardAdTimeLineItem", "onDetachedFromWindow reset", null);
        s0 s0Var = this.f377161a;
        s0Var.f159507w = true;
        s0Var.f159508x = true;
        s0Var.f159509y = null;
        s0Var.f159510z.removeCallbacksAndMessages(null);
        try {
            JSONObject jSONObject = new JSONObject();
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem");
            int i16 = s0Var.A;
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem");
            jSONObject.put("panCount", i16);
            jSONObject.put("type", 1);
            String strEncode = URLEncoder.encode(jSONObject.toString(), rv.f32703b);
            SnsInfo snsInfoI = s0Var.f159344h.i(s0Var.f159506v.f159358c);
            String aid = snsInfoI.getAid();
            if (aid == null) {
                aid = "";
            }
            g0.INSTANCE.c(17539, snsInfoI.getTimeLine().Id, aid, snsInfoI.getAdInfo().uxInfo, 1, strEncode);
            m2.j("MicroMsg.SphereImageView.SphereCardAdTimeLineItem", "KVReport, id=17539, touchCount=" + strEncode + ", snsInfo.hash=" + snsInfoI.hashCode(), null);
        } catch (Exception e16) {
            m2.e("MicroMsg.SphereImageView.SphereCardAdTimeLineItem", "kvStat exp:" + e16.toString(), null);
        }
        SnsMethodCalculate.markStartTimeMs("access$002", "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem");
        s0Var.A = 0;
        SnsMethodCalculate.markEndTimeMs("access$002", "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem");
        SnsMethodCalculate.markEndTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem$3");
    }
}
