package uu3;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SnsAdLivingStreamJumpEvent;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;

/* loaded from: classes4.dex */
public final class e1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ m2 f375759d;

    /* renamed from: e */
    public final /* synthetic */ SnsInfo f375760e;

    /* renamed from: f */
    public final /* synthetic */ au3.l f375761f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(m2 m2Var, SnsInfo snsInfo, au3.l lVar) {
        super(1);
        this.f375759d = m2Var;
        this.f375760e = snsInfo;
        this.f375761f = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        AdClickActionInfo adClickActionInfo;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$createActionButtonClick$clickAction$1");
        View v16 = (View) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$createActionButtonClick$clickAction$1");
        kotlin.jvm.internal.o.g(v16, "v");
        int i16 = au3.x.f9363a;
        SnsMethodCalculate.markStartTimeMs("tryGetIAdLandingPageJumpAnimInfoFromView", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.IAdLandingPageJumpAnimInfo$Companion");
        Object tag = v16.getTag(R.id.ptl);
        au3.x xVar = tag instanceof au3.x ? (au3.x) tag : null;
        SnsMethodCalculate.markEndTimeMs("tryGetIAdLandingPageJumpAnimInfoFromView", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.IAdLandingPageJumpAnimInfo$Companion");
        m2 m2Var = this.f375759d;
        Context contextD = m2Var.D();
        int iG = m2Var.G();
        mt3.a1 a1VarF = m2Var.F();
        SnsMethodCalculate.markStartTimeMs("getMClickStateChangeListener", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
        au3.k kVar = m2Var.I;
        SnsMethodCalculate.markEndTimeMs("getMClickStateChangeListener", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
        SnsInfo snsInfo = this.f375760e;
        au3.n nVar = new au3.n(contextD, iG, a1VarF, kVar, new d1(xVar, m2Var, snsInfo, this.f375761f));
        ADXml.AdCardActionBtnInfo adCardActionBtnInfoS = m2Var.S();
        if (adCardActionBtnInfoS != null && (adClickActionInfo = adCardActionBtnInfoS.clickActionInfo) != null) {
            nVar.o(adClickActionInfo, snsInfo);
        }
        nVar.x(xVar);
        nVar.k(v16);
        try {
            TimeLineObject timeLine = snsInfo.getTimeLine();
            kotlin.jvm.internal.o.f(timeLine, "getTimeLine(...)");
            if ((com.tencent.mm.plugin.sns.ad.widget.living.v.f153980e.a(snsInfo) && timeLine.ContentObj.f408747e == 15) || timeLine.ContentObj.f408747e == 5) {
                SnsAdLivingStreamJumpEvent snsAdLivingStreamJumpEvent = new SnsAdLivingStreamJumpEvent();
                snsAdLivingStreamJumpEvent.f52135g.f212446a = pw3.x0.V(snsInfo);
                snsAdLivingStreamJumpEvent.e();
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$createActionButtonClick$clickAction$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$createActionButtonClick$clickAction$1");
        return f0Var;
    }
}
