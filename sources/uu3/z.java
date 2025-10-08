package uu3;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class z implements au3.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ au3.x f376091a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o0 f376092b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f376093c;

    public z(au3.x xVar, o0 o0Var, SnsInfo snsInfo) {
        this.f376091a = xVar;
        this.f376092b = o0Var;
        this.f376093c = snsInfo;
    }

    @Override // au3.l
    public void a() {
        com.tencent.mm.plugin.sns.ui.listener.i iVarF;
        SnsMethodCalculate.markStartTimeMs("onPrepareOpenCanvasAnim", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$processClickableViews$1$1$11$adClickActionHandler$1");
        au3.x xVar = this.f376091a;
        if (xVar != null && (iVarF = this.f376092b.B().f()) != null) {
            iVarF.V(xVar, this.f376093c.getAdXml().forbiddenCustomAnimation);
        }
        SnsMethodCalculate.markEndTimeMs("onPrepareOpenCanvasAnim", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$processClickableViews$1$1$11$adClickActionHandler$1");
    }

    @Override // au3.l
    public View b() {
        SnsMethodCalculate.markStartTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$processClickableViews$1$1$11$adClickActionHandler$1");
        SnsMethodCalculate.markStartTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$processClickableViews$1$1$11$adClickActionHandler$1");
        d3 d3VarC = this.f376092b.C();
        ViewGroup viewGroupN = d3VarC != null ? d3VarC.n() : null;
        SnsMethodCalculate.markEndTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$processClickableViews$1$1$11$adClickActionHandler$1");
        SnsMethodCalculate.markEndTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$processClickableViews$1$1$11$adClickActionHandler$1");
        return viewGroupN;
    }
}
