package cc2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class b6 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c6 f22110d;

    /* renamed from: e */
    public final /* synthetic */ tw4.h4 f22111e;

    /* renamed from: f */
    public final /* synthetic */ int f22112f;

    public b6(c6 c6Var, tw4.h4 h4Var, int i16) {
        this.f22110d = c6Var;
        this.f22111e = h4Var;
        this.f22112f = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/moreaction/FinderLiveAnchorMoreActionBottomSheet$RecycleViewAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        tw4.t4 t4Var = this.f22110d.f22137e;
        if (t4Var != null) {
            t4Var.onMMMenuItemSelected(this.f22111e, this.f22112f);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/moreaction/FinderLiveAnchorMoreActionBottomSheet$RecycleViewAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
