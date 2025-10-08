package uz3;

import com.tencent.mm.plugin.sns.ui.item.r0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class w implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f377158d;

    /* renamed from: e */
    public final /* synthetic */ r0 f377159e;

    /* renamed from: f */
    public final /* synthetic */ x f377160f;

    public w(x xVar, String str, r0 r0Var) {
        this.f377160f = xVar;
        this.f377158d = str;
        this.f377159e = r0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem$3$2");
        x xVar = this.f377160f;
        com.tencent.mm.plugin.sns.storage.p pVar = xVar.f377161a.f159505u;
        String str = pVar != null ? pVar.f156361g : "";
        String str2 = this.f377158d;
        r0 r0Var = this.f377159e;
        if (str2 == null || !str2.equals(str)) {
            m2.e("MicroMsg.SphereImageView.SphereCardAdTimeLineItem", "before do shot, url != CardInfo.sphereImageUrl, url=" + str2 + ", info.url=" + str, null);
        } else {
            m2.j("MicroMsg.SphereImageView.SphereCardAdTimeLineItem", "do shot", null);
            wx3.v.f(r0Var.K0, str, "scene_timeline");
            xVar.f377161a.f159507w = false;
        }
        m2.j("MicroMsg.SphereImageView.SphereCardAdTimeLineItem", "enable touch and sensor after shot, isInLowPriority=" + xVar.f377161a.D, null);
        if (!xVar.f377161a.D) {
            r0Var.K0.setSensorEnabled(true);
        }
        r0Var.K0.setTouchEnabled(true);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem$3$2");
    }
}
