package y62;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class jh implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ th f431017d;

    public jh(th thVar) {
        this.f431017d = thVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/LiveGiftCustomGiftController$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.ui.widget.dialog.o3 o3Var = this.f431017d.f431792n;
        if (o3Var != null) {
            o3Var.z();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/LiveGiftCustomGiftController$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
