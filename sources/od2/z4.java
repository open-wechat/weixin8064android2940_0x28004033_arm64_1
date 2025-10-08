package od2;

import android.view.View;
import java.util.ArrayList;
import wq4.wl2;

/* loaded from: classes3.dex */
public final class z4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b5 f318758d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f318759e;

    public z4(b5 b5Var, int i16) {
        this.f318758d = b5Var;
        this.f318759e = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        di5.p pVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveLinkInviteAnchorSearchAdapter$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b5 b5Var = this.f318758d;
        ArrayList arrayList2 = b5Var.f318014d;
        int i16 = this.f318759e;
        wl2 wl2Var = (wl2) ph5.n0.Y(arrayList2, i16);
        if (wl2Var != null && (pVar = b5Var.f318018h) != null) {
            pVar.invoke(Integer.valueOf(i16), wl2Var);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveLinkInviteAnchorSearchAdapter$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
