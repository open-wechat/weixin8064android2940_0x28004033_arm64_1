package uu3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pp;

/* loaded from: classes4.dex */
public final class r0 implements au3.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ pp f375999a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z0 f376000b;

    public r0(pp ppVar, z0 z0Var) {
        this.f375999a = ppVar;
        this.f376000b = z0Var;
    }

    @Override // au3.l
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onPrepareOpenCanvasAnim", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem$fillItem$3");
        com.tencent.mm.plugin.sns.ui.listener.i iVar = this.f375999a.f160248f;
        if (iVar != null) {
            iVar.O(z0.G(this.f376000b));
        }
        SnsMethodCalculate.markEndTimeMs("onPrepareOpenCanvasAnim", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem$fillItem$3");
    }

    @Override // au3.l
    public View b() {
        SnsMethodCalculate.markStartTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem$fillItem$3");
        SnsMethodCalculate.markStartTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem$fillItem$3");
        SnsMethodCalculate.markEndTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem$fillItem$3");
        SnsMethodCalculate.markEndTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem$fillItem$3");
        return null;
    }
}
