package uu3;

import android.app.Activity;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class a0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Activity f375678d;

    /* renamed from: e */
    public final /* synthetic */ o0 f375679e;

    /* renamed from: f */
    public final /* synthetic */ AdClickActionInfo f375680f;

    /* renamed from: g */
    public final /* synthetic */ SnsInfo f375681g;

    /* renamed from: h */
    public final /* synthetic */ boolean f375682h;

    /* renamed from: i */
    public final /* synthetic */ View f375683i;

    public a0(Activity activity, o0 o0Var, AdClickActionInfo adClickActionInfo, SnsInfo snsInfo, boolean z16, View view) {
        this.f375678d = activity;
        this.f375679e = o0Var;
        this.f375680f = adClickActionInfo;
        this.f375681g = snsInfo;
        this.f375682h = z16;
        this.f375683i = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$processClickableViews$1$1$11");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/timeline/item/dynamicview/AbsDynamicComponent$processClickableViews$1$1$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SnsMethodCalculate.markStartTimeMs("tryGetIAdLandingPageJumpAnimInfoFromView", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.IAdLandingPageJumpAnimInfo$Companion");
        Object tag = view != null ? view.getTag(R.id.ptl) : null;
        au3.x xVar = tag instanceof au3.x ? (au3.x) tag : null;
        SnsMethodCalculate.markEndTimeMs("tryGetIAdLandingPageJumpAnimInfoFromView", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.IAdLandingPageJumpAnimInfo$Companion");
        Activity activity = this.f375678d;
        o0 o0Var = this.f375679e;
        int iG = o0Var.G();
        mt3.a1 a1VarF = o0Var.F();
        SnsInfo snsInfo = this.f375681g;
        au3.n nVar = new au3.n(activity, iG, a1VarF, null, new z(xVar, o0Var, snsInfo));
        AdClickActionInfo adClickActionInfo = this.f375680f;
        adClickActionInfo.f152819a = 15;
        nVar.n(new au3.c(adClickActionInfo, this.f375681g, 0, null, true, this.f375682h ? 1 : 2, false, null, 204, null));
        nr3.i4 i4Var = nr3.i4.f313689a;
        View view2 = this.f375683i;
        String localid = snsInfo.getLocalid();
        TimeLineObject timeLine = snsInfo.getTimeLine();
        SnsMethodCalculate.markStartTimeMs("getSnsContext", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        SnsMethodCalculate.markEndTimeMs("getSnsContext", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        i4Var.a(view2, localid, timeLine, o0Var.f375947r, o0Var.G(), o0Var.F(), nVar, this.f375682h);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/timeline/item/dynamicview/AbsDynamicComponent$processClickableViews$1$1$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$processClickableViews$1$1$11");
    }
}
