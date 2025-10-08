package ry3;

import android.view.View;
import com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideRecyclerView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class n0 implements au3.l {

    /* renamed from: a */
    public final /* synthetic */ o0 f350743a;

    public n0(o0 o0Var) {
        this.f350743a = o0Var;
    }

    @Override // au3.l
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onPrepareOpenCanvasAnim", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem$ClickActionHandler");
        o0 o0Var = this.f350743a;
        com.tencent.mm.plugin.sns.ui.listener.i iVar = o0Var.f350798n;
        if (iVar != null) {
            iVar.K(o0Var);
        }
        SnsMethodCalculate.markEndTimeMs("onPrepareOpenCanvasAnim", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem$ClickActionHandler");
    }

    @Override // au3.l
    public View b() {
        SnsMethodCalculate.markStartTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem$ClickActionHandler");
        SnsMethodCalculate.markStartTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem$ClickActionHandler");
        AdSlideRecyclerView adSlideRecyclerView = this.f350743a.f350750t;
        SnsMethodCalculate.markEndTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem$ClickActionHandler");
        SnsMethodCalculate.markEndTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem$ClickActionHandler");
        return adSlideRecyclerView;
    }
}
