package uu3;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class d1 implements au3.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ au3.x f375723a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m2 f375724b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f375725c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ au3.l f375726d;

    public d1(au3.x xVar, m2 m2Var, SnsInfo snsInfo, au3.l lVar) {
        this.f375723a = xVar;
        this.f375724b = m2Var;
        this.f375725c = snsInfo;
        this.f375726d = lVar;
    }

    @Override // au3.l
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onPrepareOpenCanvasAnim", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$createActionButtonClick$clickAction$1$mAdClickActionHandler$1");
        au3.x xVar = this.f375723a;
        if (xVar != null) {
            com.tencent.mm.plugin.sns.ui.listener.i iVarF = this.f375724b.B().f();
            if (iVarF != null) {
                iVarF.V(xVar, this.f375725c.getAdXml().forbiddenCustomAnimation);
            }
        } else {
            au3.l lVar = this.f375726d;
            if (lVar != null) {
                lVar.a();
            }
        }
        SnsMethodCalculate.markEndTimeMs("onPrepareOpenCanvasAnim", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$createActionButtonClick$clickAction$1$mAdClickActionHandler$1");
    }

    @Override // au3.l
    public View b() {
        SnsMethodCalculate.markStartTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$createActionButtonClick$clickAction$1$mAdClickActionHandler$1");
        SnsMethodCalculate.markStartTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$createActionButtonClick$clickAction$1$mAdClickActionHandler$1");
        d3 d3VarC = this.f375724b.C();
        ViewGroup viewGroupN = d3VarC != null ? d3VarC.n() : null;
        SnsMethodCalculate.markEndTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$createActionButtonClick$clickAction$1$mAdClickActionHandler$1");
        SnsMethodCalculate.markEndTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$createActionButtonClick$clickAction$1$mAdClickActionHandler$1");
        return viewGroupN;
    }
}
