package gv3;

import android.view.View;
import au3.n;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import uq3.z0;

/* loaded from: classes4.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ h f256396d;

    /* renamed from: e */
    public final /* synthetic */ z0 f256397e;

    /* renamed from: f */
    public final /* synthetic */ SnsInfo f256398f;

    public a(h hVar, z0 z0Var, SnsInfo snsInfo) {
        this.f256396d = hVar;
        this.f256397e = z0Var;
        this.f256398f = snsInfo;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.widget.adgamegift.AdWxaGameGiftTagComponent$bindComponentModel$3");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/widget/adgamegift/AdWxaGameGiftTagComponent$bindComponentModel$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        h hVar = this.f256396d;
        m2.j(hVar.j(), "click mWxaGameGiftTagViewContent", null);
        z0 z0Var = this.f256397e;
        if (z0Var.a() != null) {
            z0Var.a().f152819a = 20;
            SnsMethodCalculate.markStartTimeMs("getAdClickActionHandler", "com.tencent.mm.plugin.sns.ad.widget.adgamegift.AdWxaGameGiftTagComponent");
            SnsMethodCalculate.markEndTimeMs("getAdClickActionHandler", "com.tencent.mm.plugin.sns.ad.widget.adgamegift.AdWxaGameGiftTagComponent");
            n nVar = hVar.f256406p;
            if (nVar != null) {
                nVar.n(new au3.c(z0Var.a(), this.f256398f, 0, null, false, 0, false, null, 252, null));
            }
            SnsMethodCalculate.markStartTimeMs("getAdClickActionHandler", "com.tencent.mm.plugin.sns.ad.widget.adgamegift.AdWxaGameGiftTagComponent");
            SnsMethodCalculate.markEndTimeMs("getAdClickActionHandler", "com.tencent.mm.plugin.sns.ad.widget.adgamegift.AdWxaGameGiftTagComponent");
            if (nVar != null) {
                nVar.k(view);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/widget/adgamegift/AdWxaGameGiftTagComponent$bindComponentModel$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.widget.adgamegift.AdWxaGameGiftTagComponent$bindComponentModel$3");
    }
}
