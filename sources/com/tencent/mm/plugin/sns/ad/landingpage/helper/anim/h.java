package com.tencent.mm.plugin.sns.ad.landingpage.helper.anim;

import android.util.Pair;
import android.view.View;
import com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPageRandomPickCardView;
import com.tencent.mm.plugin.sns.ad.landingpage.component.comp.r3;
import com.tencent.mm.plugin.sns.ad.landingpage.component.comp.v3;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.rtmp.TXLiveConstants;
import java.util.ArrayList;
import java.util.Collections;
import pw3.x0;

/* loaded from: classes4.dex */
public class h implements rr3.d0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i0 f153372a;

    public h(i0 i0Var) {
        this.f153372a = i0Var;
    }

    @Override // rr3.d0
    public void a(View view, rr3.s sVar, int i16) {
        SnsMethodCalculate.markStartTimeMs("onItemClick", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$13");
        if (this.f153372a.E()) {
            x0.H0(new long[]{0, 40});
            m2.e("AdLandingPageEggCardHelper", "onItemClick, in previewMode, idx=" + i16, null);
            this.f153372a.M();
            SnsMethodCalculate.markEndTimeMs("onItemClick", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$13");
            return;
        }
        String strN = i0.p(this.f153372a).N();
        if (strN != null && strN.equals(sVar.b())) {
            m2.e("AdLandingPageEggCardHelper", "onItemClick, repeat click same card, idx=" + i16 + ", cardId=" + strN, null);
            SnsMethodCalculate.markEndTimeMs("onItemClick", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$13");
            return;
        }
        boolean zG = sVar.g();
        r3 r3VarP = i0.p(this.f153372a);
        r3VarP.getClass();
        SnsMethodCalculate.markStartTimeMs("onItemClick", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp");
        if (zG) {
            r3VarP.f153205u++;
        } else {
            r3VarP.f153206v++;
        }
        m2.j("AdLandingRandomPickCardComp", "onItemClick, isPicked=" + zG + ", pickedClickNum=" + r3VarP.f153205u + ", unPickedClickNum=" + r3VarP.f153206v, null);
        SnsMethodCalculate.markEndTimeMs("onItemClick", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp");
        m2.j("AdLandingPageEggCardHelper", "onItemClick, idx=" + i16 + ", isPicked=" + zG + ", currentSelectCardId=" + strN, null);
        if (zG) {
            String strB = sVar.b();
            if (i0.q(this.f153372a) != null) {
                i0.q(this.f153372a).O(1);
            }
            i0 i0Var = this.f153372a;
            i0Var.getClass();
            SnsMethodCalculate.markStartTimeMs("selectLocalCard", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
            com.tencent.mm.plugin.sns.ad.landingpage.component.comp.b0 b0Var = i0Var.f153383g;
            if (b0Var == null || strB == null) {
                m2.e("AdLandingPageEggCardHelper", "selectLocalCard, err param, cardId=" + strB, null);
            } else {
                SnsMethodCalculate.markStartTimeMs("getCurrentShowCompInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
                nx3.d0 d0Var = b0Var.f153030x;
                SnsMethodCalculate.markEndTimeMs("getCurrentShowCompInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
                String strN2 = i0Var.C.N();
                if (d0Var == null || !strB.equals(d0Var.A) || x8.K0(strN2)) {
                    x0.H0(new long[]{0, 40});
                    m2.j("AdLandingPageEggCardHelper", "maybe click same card, cardId=" + strB + ", selectCardIdFromPickCardComp=" + strN2, null);
                    String strB2 = rr3.b0.b(i0Var.f153377a.r7().i(), strB);
                    if (i0Var.F() && i0Var.f153402z != null) {
                        SnsMethodCalculate.markStartTimeMs("isHbCardExtInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
                        boolean z16 = com.tencent.mm.plugin.sns.ad.landingpage.component.comp.b0.V(strB2) == 2;
                        SnsMethodCalculate.markEndTimeMs("isHbCardExtInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
                        if (!z16) {
                            m2.j("AdLandingPageEggCardHelper", "selectLocalCard, no picked hbCard, show giveHb style", null);
                            strB2 = i0Var.f153402z.c();
                        }
                    }
                    h0 h0Var = new h0(strB, strB2);
                    String strE0 = i0Var.f153383g.e0(h0Var.f153373a, h0Var.f153374b);
                    i0Var.f153384h = h0Var;
                    i0Var.S.removeCallbacksAndMessages(null);
                    i0Var.S.sendEmptyMessageDelayed(4, 150L);
                    View view2 = i0Var.f153382f;
                    if (view2 != null) {
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(Float.valueOf(1.0f));
                        Collections.reverse(arrayList);
                        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper", "selectLocalCard", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                        view2.setAlpha(((Float) arrayList.get(0)).floatValue());
                        ie0.a.f(view2, "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper", "selectLocalCard", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    }
                    View viewP = com.tencent.mm.plugin.sns.ad.landingpage.component.comp.b0.P(i0Var.f153383g.X());
                    if (viewP != null) {
                        ArrayList arrayList2 = new ArrayList();
                        ThreadLocal threadLocal2 = je0.c.f279565a;
                        arrayList2.add(Float.valueOf(1.0f));
                        Collections.reverse(arrayList2);
                        ie0.a.d(viewP, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper", "selectLocalCard", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                        viewP.setAlpha(((Float) arrayList2.get(0)).floatValue());
                        ie0.a.f(viewP, "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper", "selectLocalCard", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    }
                    m2.j("AdLandingPageEggCardHelper", "selectLocalCard, cardInfo=" + h0Var + ", displayCardId=" + strE0, null);
                    r3 r3Var = i0Var.C;
                    if (r3Var != null) {
                        r3Var.P();
                        r3 r3Var2 = i0Var.C;
                        r3Var2.getClass();
                        SnsMethodCalculate.markStartTimeMs("setSelectCardWithAnim", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp");
                        AdLandingPageRandomPickCardView adLandingPageRandomPickCardView = r3Var2.f153204t;
                        if (adLandingPageRandomPickCardView != null) {
                            adLandingPageRandomPickCardView.setSelectWithAnim(strE0);
                        }
                        SnsMethodCalculate.markEndTimeMs("setSelectCardWithAnim", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp");
                    }
                    i0Var.f153383g.a0();
                    i0Var.f153383g.h0(false, false, -1);
                    Pair pairW = i0Var.w();
                    v3 v3Var = i0Var.H;
                    if (v3Var != null && pairW != null) {
                        v3Var.N((Integer) pairW.first, (String) pairW.second);
                    }
                    i0Var.f153383g.O();
                } else {
                    m2.s("AdLandingPageEggCardHelper", "selectLocalCard, same card, cardId=" + strB + ", selectCardIdFromPickCardComp=" + strN2, null);
                    SnsMethodCalculate.markEndTimeMs("selectLocalCard", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(TXLiveConstants.PLAY_WARNING_VIDEO_TIMESTAMP_ROLLBACK, 10);
                }
            }
            SnsMethodCalculate.markEndTimeMs("selectLocalCard", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(TXLiveConstants.PLAY_WARNING_VIDEO_TIMESTAMP_ROLLBACK, 10);
        } else {
            x0.H0(new long[]{0, 40});
            i0 i0Var2 = this.f153372a;
            SnsMethodCalculate.markStartTimeMs("access$502", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
            i0Var2.E = i16;
            SnsMethodCalculate.markEndTimeMs("access$502", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
            r3 r3VarP2 = i0.p(this.f153372a);
            int iO = i0.o(this.f153372a);
            r3VarP2.getClass();
            SnsMethodCalculate.markStartTimeMs("setClickIndex", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp");
            r3VarP2.f153207w = iO;
            SnsMethodCalculate.markEndTimeMs("setClickIndex", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp");
            if (i0.q(this.f153372a) != null) {
                i0.q(this.f153372a).O(0);
            }
            this.f153372a.J();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(TXLiveConstants.PLAY_WARNING_VIDEO_TIMESTAMP_ROLLBACK, 9);
        }
        SnsMethodCalculate.markEndTimeMs("onItemClick", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$13");
    }
}
