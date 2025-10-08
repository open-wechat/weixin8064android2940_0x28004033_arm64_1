package rv3;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class i1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k1 f350104d;

    public i1(k1 k1Var) {
        this.f350104d = k1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent$setClickEvent$2");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/widget/interactionlabel/AdStateSettingBarComponent$setClickEvent$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        k1 k1Var = this.f350104d;
        ViewGroup viewGroupZ = k1.z(k1Var);
        boolean z16 = false;
        if (viewGroupZ != null && viewGroupZ.getVisibility() == 0) {
            z16 = true;
        }
        if (z16) {
            k1Var.getClass();
            SnsMethodCalculate.markStartTimeMs("getAdClickActionHandler", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent");
            SnsMethodCalculate.markEndTimeMs("getAdClickActionHandler", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent");
            au3.n nVar = k1Var.f350125r;
            if (nVar != null) {
                nVar.k(view);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/widget/interactionlabel/AdStateSettingBarComponent$setClickEvent$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent$setClickEvent$2");
    }
}
