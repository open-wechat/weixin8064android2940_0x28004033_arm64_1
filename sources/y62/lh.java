package y62;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class lh implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ th f431187d;

    public lh(th thVar) {
        this.f431187d = thVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/LiveGiftCustomGiftController$initView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        th thVar = this.f431187d;
        thVar.R3(thVar.B);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/LiveGiftCustomGiftController$initView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
