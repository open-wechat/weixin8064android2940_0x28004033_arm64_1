package uu3;

import android.view.View;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class h0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ o0 f375804d;

    /* renamed from: e */
    public final /* synthetic */ SnsInfo f375805e;

    /* renamed from: f */
    public final /* synthetic */ d3 f375806f;

    public h0(o0 o0Var, SnsInfo snsInfo, d3 d3Var) {
        this.f375804d = o0Var;
        this.f375805e = snsInfo;
        this.f375806f = d3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$processClickableViews$1$1$8");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/timeline/item/dynamicview/AbsDynamicComponent$processClickableViews$1$1$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o0 o0Var = this.f375804d;
        au3.n nVar = new au3.n(o0Var.D(), o0Var.G(), o0Var.F(), null, null);
        nr3.i4 i4Var = nr3.i4.f313689a;
        SnsInfo snsInfo = this.f375805e;
        com.tencent.mm.plugin.sns.ui.listener.i iVarF = o0Var.B().f();
        ph5.p0 p0Var = ph5.p0.f327427d;
        nVar.x(nr3.i4.c(i4Var, snsInfo, 1, iVarF, null, p0Var, p0Var, null, null, 128, null));
        uq3.z0 z0Var = this.f375806f.d().f306790b.adWeAppGameGiftTagInfo;
        AdClickActionInfo adClickActionInfoA = z0Var != null ? z0Var.a() : null;
        if (adClickActionInfoA != null) {
            adClickActionInfoA.f152819a = 20;
            nVar.n(new au3.c(adClickActionInfoA, this.f375805e, 0, null, false, 0, false, null, 252, null));
            nVar.k(view);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/timeline/item/dynamicview/AbsDynamicComponent$processClickableViews$1$1$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$processClickableViews$1$1$8");
    }
}
