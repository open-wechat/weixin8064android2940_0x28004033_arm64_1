package sk2;

import android.view.View;
import fk2.o3;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class w implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f357018d;

    public w(b0 b0Var) {
        this.f357018d = b0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/share/FinderShareGuideNextUIC$initClose$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b0 b0Var = this.f357018d;
        b0Var.Q3(0L);
        o3.b(o3.f230525a, b0Var.getActivity(), 5, null, 4, null);
        b0Var.clear();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/share/FinderShareGuideNextUIC$initClose$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
