package sk2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class x implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ b0 f357019d;

    public x(b0 b0Var) {
        this.f357019d = b0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/share/FinderShareGuideNextUIC$initCover$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b0.P3(this.f357019d, 4);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/share/FinderShareGuideNextUIC$initCover$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
