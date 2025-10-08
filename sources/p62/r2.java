package p62;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class r2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b3 f325097d;

    public r2(b3 b3Var) {
        this.f325097d = b3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/component/FinderLiveCastScreenViewCallback$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b2 b2Var = this.f325097d.f324634g;
        if (b2Var != null) {
            ((k2) b2Var).c();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/component/FinderLiveCastScreenViewCallback$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
