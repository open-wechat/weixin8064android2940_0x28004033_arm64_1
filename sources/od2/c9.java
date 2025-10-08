package od2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class c9 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ a9 f318057d;

    /* renamed from: e */
    public final /* synthetic */ b9 f318058e;

    /* renamed from: f */
    public final /* synthetic */ d9 f318059f;

    public c9(a9 a9Var, b9 b9Var, d9 d9Var) {
        this.f318057d = a9Var;
        this.f318058e = b9Var;
        this.f318059f = d9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveWhiteListAdapter$bindWhiteListViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a9 a9Var = this.f318057d;
        if (a9Var != null) {
            a9Var.f317990a = (a9Var == null || a9Var.f317990a) ? false : true;
        }
        this.f318058e.f318031d.setChecked(a9Var != null && a9Var.f317990a);
        di5.a aVar = this.f318059f.f318091d;
        if (aVar != null) {
            aVar.invoke();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveWhiteListAdapter$bindWhiteListViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
