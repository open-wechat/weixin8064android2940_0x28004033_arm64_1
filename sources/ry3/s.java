package ry3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.f9;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class s implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ u f350774d;

    public s(u uVar) {
        this.f350774d = uVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.detail.item.AdNormalSightDetailItem$3");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/detail/item/AdNormalSightDetailItem$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        u uVar = this.f350774d;
        f9 f9Var = uVar.f350795h;
        if (f9Var != null && f9Var.f158537h != null) {
            m2.j("MicroMsg.AdNormalSightDetailItem", "on ad content click, snsid ", null);
            uVar.f350795h.f158537h.performClick();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/detail/item/AdNormalSightDetailItem$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.detail.item.AdNormalSightDetailItem$3");
    }
}
