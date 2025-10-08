package vz3;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.plugin.sns.storage.x;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.b1;
import com.tencent.mm.sdk.platformtools.m2;
import uq3.w;

/* loaded from: classes4.dex */
public class n implements b1 {

    /* renamed from: a */
    public final /* synthetic */ o f387572a;

    public n(o oVar) {
        this.f387572a = oVar;
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.b1
    public void onCancel() {
        SnsMethodCalculate.markStartTimeMs("onCancel", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.LongPressAdBusiness$1");
        SnsMethodCalculate.markEndTimeMs("onCancel", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.LongPressAdBusiness$1");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.b1
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.LongPressAdBusiness$1");
        try {
            m2.j("LongPressAdBusiness", "SnsAdTouchProgressView onClick", null);
            this.f387572a.f387543f.f386224o.f158533d.performClick();
        } catch (Exception e16) {
            m2.e("LongPressAdBusiness", "SnsAdTouchProgressView onClick exp=" + e16.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.LongPressAdBusiness$1");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.b1
    public void onFinish() {
        x xVar;
        SnsMethodCalculate.markStartTimeMs("onFinish", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.LongPressAdBusiness$1");
        o oVar = this.f387572a;
        oVar.f387543f.T.f386202b = true;
        com.tencent.mm.plugin.sns.storage.n nVar = oVar.f387547m;
        w wVar = null;
        if (nVar == null || nVar.gestureClickActionInfo == null) {
            m2.j("LongPressAdBusiness", "no gestureClickActionInfo", null);
            Bundle bundle = new Bundle();
            bundle.putBoolean("ad_no_click_anim", true);
            oVar.r(bundle);
            oVar.l();
            oVar.k(28);
        } else {
            m2.j("LongPressAdBusiness", "has gestureClickActionInfo", null);
            if (oVar.f387546i.getAdXml().adEggAnimationInfo != null) {
                m2.j("LongPressAdBusiness", "has adEggAnimationInfo", null);
                wVar = oVar.f387546i.getAdXml().adEggAnimationInfo;
            } else {
                com.tencent.mm.plugin.sns.storage.n nVar2 = oVar.f387547m;
                SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.LongPressAdBusiness");
                SnsMethodCalculate.markStartTimeMs("hasOldLongPressAnim", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.LongPressAdBusiness");
                boolean z16 = (nVar2 == null || (xVar = nVar2.f156337k) == null || TextUtils.isEmpty(xVar.f156429d)) ? false : true;
                SnsMethodCalculate.markEndTimeMs("hasOldLongPressAnim", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.LongPressAdBusiness");
                SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.LongPressAdBusiness");
                if (z16) {
                    m2.j("LongPressAdBusiness", "has oldLongPressAnim", null);
                    wVar = new w();
                    wVar.f375041a = 5;
                    uq3.t tVar = new uq3.t();
                    wVar.randomSpriteAnimInfo = tVar;
                    x xVar2 = oVar.f387547m.f156337k;
                    tVar.f375029a = xVar2.f156430e;
                    tVar.f375031c = xVar2.f156432g;
                    tVar.spriteImageUrl = xVar2.f156429d;
                    tVar.f375030b = xVar2.f156431f;
                } else {
                    m2.j("LongPressAdBusiness", "no adEggAnimationInfo, and no oldLongPressAnim", null);
                }
            }
            oVar.f387547m.gestureClickActionInfo.f152819a = 17;
            vq3.g gVar = new vq3.g();
            gVar.f(oVar.f387548n);
            gVar.e(oVar.f387546i);
            gVar.c(oVar.f387547m.gestureClickActionInfo);
            gVar.d(oVar.f387542e);
            gVar.a(wVar);
            gVar.b(oVar.f387550p);
            vu3.d dVar = oVar.f387543f;
            SnsMethodCalculate.markStartTimeMs("fullCardWrapViewHolder", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI$Builder");
            vq3.f fVar = gVar.f385518a;
            fVar.f385517i = dVar;
            SnsMethodCalculate.markEndTimeMs("fullCardWrapViewHolder", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI$Builder");
            com.tencent.mm.plugin.sns.ui.listener.i iVar = oVar.f387545h;
            SnsMethodCalculate.markStartTimeMs("timelineClickListener", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI$Builder");
            fVar.f385516h = iVar;
            SnsMethodCalculate.markEndTimeMs("timelineClickListener", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI$Builder");
            gVar.g(oVar.f387541d);
        }
        SnsMethodCalculate.markEndTimeMs("onFinish", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.LongPressAdBusiness$1");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.b1
    public void onStart() {
        SnsMethodCalculate.markStartTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.LongPressAdBusiness$1");
        SnsMethodCalculate.markEndTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.LongPressAdBusiness$1");
    }
}
