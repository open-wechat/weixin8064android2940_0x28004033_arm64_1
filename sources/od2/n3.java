package od2;

import android.view.View;
import java.util.ArrayList;
import wq4.th1;

/* loaded from: classes.dex */
public final class n3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o3 f318398d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ th1 f318399e;

    public n3(o3 o3Var, th1 th1Var) {
        this.f318398d = o3Var;
        this.f318399e = th1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveFansListAdapter$bindFansItem$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.l lVar = this.f318398d.f318436h;
        if (lVar != null) {
            lVar.invoke(this.f318399e);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveFansListAdapter$bindFansItem$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
