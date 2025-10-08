package dv3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class s implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ t f216516d;

    public s(t tVar) {
        this.f216516d = tVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent$setClickEvent$3");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/widget/adSingleProduct/AdSingleProductComponent$setClickEvent$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t tVar = this.f216516d;
        tVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getAdClickActionHandler", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        SnsMethodCalculate.markEndTimeMs("getAdClickActionHandler", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        au3.n nVar = tVar.f216521r;
        if (nVar != null) {
            nVar.k(view);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/widget/adSingleProduct/AdSingleProductComponent$setClickEvent$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent$setClickEvent$3");
    }
}
