package p62;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class z2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ b3 f325254d;

    public z2(b3 b3Var) {
        this.f325254d = b3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/component/FinderLiveCastScreenViewCallback$refreshByMode$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b3 b3Var = this.f325254d;
        b3Var.getClass();
        b3Var.e(0);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/component/FinderLiveCastScreenViewCallback$refreshByMode$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
