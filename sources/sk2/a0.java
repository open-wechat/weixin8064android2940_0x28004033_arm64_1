package sk2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class a0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ b0 f356937d;

    public a0(b0 b0Var) {
        this.f356937d = b0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/share/FinderShareGuideNextUIC$refreshDesc$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b0.P3(this.f356937d, 4);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/share/FinderShareGuideNextUIC$refreshDesc$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
