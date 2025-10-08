package ir3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class e implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ g f272189d;

    public e(g gVar) {
        this.f272189d = gVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.halfscreen.AdDownloadAppHalfScreenHelper$showBottomSheet$2");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/halfscreen/AdDownloadAppHalfScreenHelper$showBottomSheet$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SnsMethodCalculate.markStartTimeMs("access$getMBottomSheet$p", "com.tencent.mm.plugin.sns.ad.halfscreen.AdDownloadAppHalfScreenHelper");
        g gVar = this.f272189d;
        i1 i1Var = gVar.A;
        SnsMethodCalculate.markEndTimeMs("access$getMBottomSheet$p", "com.tencent.mm.plugin.sns.ad.halfscreen.AdDownloadAppHalfScreenHelper");
        if (i1Var != null) {
            i1Var.r(gVar.g(), true);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/halfscreen/AdDownloadAppHalfScreenHelper$showBottomSheet$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.halfscreen.AdDownloadAppHalfScreenHelper$showBottomSheet$2");
    }
}
