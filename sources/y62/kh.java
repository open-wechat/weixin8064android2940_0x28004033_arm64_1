package y62;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class kh implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ th f431113d;

    public kh(th thVar) {
        this.f431113d = thVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/LiveGiftCustomGiftController$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        th thVar = this.f431113d;
        com.tencent.mm.ui.widget.dialog.o3 o3Var = thVar.f431792n;
        if (o3Var != null) {
            o3Var.z();
        }
        ld2.u.p(thVar, null, null, new bh(thVar, null), 3, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/LiveGiftCustomGiftController$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
