package ir3;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f272183d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f272184e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f272185f;

    public c(i1 i1Var, Context context, String str) {
        this.f272183d = i1Var;
        this.f272184e = context;
        this.f272185f = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.halfscreen.AdAddBrandHalfScreenHelper$showBottomSheet$2");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/halfscreen/AdAddBrandHalfScreenHelper$showBottomSheet$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i1 i1Var = this.f272183d;
        if (i1Var.i()) {
            i1Var.t();
        }
        hw3.f.f(this.f272184e, this.f272185f);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/halfscreen/AdAddBrandHalfScreenHelper$showBottomSheet$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.halfscreen.AdAddBrandHalfScreenHelper$showBottomSheet$2");
    }
}
