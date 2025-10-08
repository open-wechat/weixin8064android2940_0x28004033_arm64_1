package ry3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class t0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f350777d;

    /* renamed from: e */
    public final /* synthetic */ u0 f350778e;

    public t0(u0 u0Var, String str) {
        this.f350778e = u0Var;
        this.f350777d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem$3$2");
        u0 u0Var = this.f350778e;
        String str = v0.n(u0Var.f350790a) != null ? v0.n(u0Var.f350790a).f156361g : "";
        String str2 = this.f350777d;
        if (str2 == null || !str2.equals(str)) {
            m2.e("MicroMsg.SphereImageView.SphereCardAdDetailItem", "before do shot, url != CardInfo.sphereImageUrl, url=" + str2 + ", info.url=" + str, null);
        } else {
            m2.j("MicroMsg.SphereImageView.SphereCardAdDetailItem", "do shot", null);
            wx3.v.f(u0Var.f350790a.f350808x, str, "scene_timeline");
        }
        m2.j("MicroMsg.SphereImageView.SphereCardAdDetailItem", "enable touch and sensor after shot", null);
        u0Var.f350790a.f350808x.setSensorEnabled(true);
        u0Var.f350790a.f350808x.setTouchEnabled(true);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem$3$2");
    }
}
