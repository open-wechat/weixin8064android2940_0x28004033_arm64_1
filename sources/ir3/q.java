package ir3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class q implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f272208d;

    public q(kotlin.jvm.internal.h0 h0Var) {
        this.f272208d = h0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        i1 i1Var;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFireworkGuideHalfScreenHelper$showBottomSheet$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/halfscreen/AdFireworkGuideHalfScreenHelper$showBottomSheet$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.h0 h0Var = this.f272208d;
        i1 i1Var2 = (i1) h0Var.f292782d;
        boolean z16 = false;
        if (i1Var2 != null && i1Var2.i()) {
            z16 = true;
        }
        if (z16 && (i1Var = (i1) h0Var.f292782d) != null) {
            i1Var.t();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/halfscreen/AdFireworkGuideHalfScreenHelper$showBottomSheet$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFireworkGuideHalfScreenHelper$showBottomSheet$1");
    }
}
