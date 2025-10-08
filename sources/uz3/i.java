package uz3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class i implements xv3.e {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.sns.ui.item.n f377132a;

    public i(com.tencent.mm.plugin.sns.ui.item.n nVar) {
        this.f377132a = nVar;
    }

    @Override // xv3.e
    public void a() {
        View view;
        SnsMethodCalculate.markStartTimeMs("onShake", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem$6");
        com.tencent.mm.plugin.sns.ui.item.n nVar = this.f377132a;
        nVar.getClass();
        SnsMethodCalculate.markStartTimeMs("doOnShake", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
        try {
            if (nVar.f159474t.f159365f0.f158537h.getVisibility() == 0) {
                view = nVar.f159474t.f159365f0.f158537h;
                m2.j("MiroMsg.CardAdTimeLineItem", "doOnShake, sight", null);
            } else if (nVar.f159474t.K0.getVisibility() == 0) {
                view = nVar.f159474t.K0;
                m2.j("MiroMsg.CardAdTimeLineItem", "doOnShake, img", null);
            } else {
                view = null;
            }
            if (view != null) {
                m2.j("MiroMsg.CardAdTimeLineItem", "doOnShake, succ", null);
                view.performClick();
            } else {
                m2.e("MiroMsg.CardAdTimeLineItem", "doOnShake, clickView==null", null);
            }
        } catch (Exception e16) {
            m2.e("MiroMsg.CardAdTimeLineItem", "doOnShake, exp=" + e16, null);
            pw3.p.c("doOnShake, cardAd", e16);
        }
        SnsMethodCalculate.markEndTimeMs("doOnShake", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
        SnsMethodCalculate.markEndTimeMs("onShake", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem$6");
    }
}
