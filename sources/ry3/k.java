package ry3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class k implements au3.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f350726a;

    public k(p pVar) {
        this.f350726a = pVar;
    }

    @Override // au3.l
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onPrepareOpenCanvasAnim", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem$initView$3");
        p pVar = this.f350726a;
        pVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getClickListener", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem");
        SnsMethodCalculate.markEndTimeMs("getClickListener", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem");
        com.tencent.mm.plugin.sns.ui.listener.i iVar = pVar.f350759r;
        if (iVar != null) {
            iVar.K(pVar);
        }
        SnsMethodCalculate.markEndTimeMs("onPrepareOpenCanvasAnim", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem$initView$3");
    }

    @Override // au3.l
    public View b() {
        SnsMethodCalculate.markStartTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem$initView$3");
        SnsMethodCalculate.markStartTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem$initView$3");
        SnsMethodCalculate.markEndTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem$initView$3");
        SnsMethodCalculate.markEndTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem$initView$3");
        return null;
    }
}
