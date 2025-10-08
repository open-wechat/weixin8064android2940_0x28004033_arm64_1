package ge2;

import android.view.View;
import java.util.ArrayList;
import wq4.ry1;
import y62.da;
import y62.ta;
import yc2.q1;

/* loaded from: classes.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f237740d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ry1 f237741e;

    public g(l lVar, ry1 ry1Var) {
        this.f237740d = lVar;
        this.f237741e = ry1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/adapters/FinderLiveTaskCardAdapter$onBindViewHolder$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        da daVar = ta.f431769x;
        l lVar = this.f237740d;
        tb2.e liveRoomData = lVar.f237751d.getLiveRoomData();
        ry1 ry1Var = this.f237741e;
        daVar.a(liveRoomData, 2, 8, (24 & 8) != 0 ? null : ry1Var.getString(0), (24 & 16) != 0 ? null : null);
        daVar.c(lVar.f237751d.getLiveRoomData(), q1.H2, ry1Var.getString(0));
        ta taVar = (ta) lVar.f237751d.controller(ta.class);
        if (taVar != null) {
            ta.S3(taVar, null, 1, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/adapters/FinderLiveTaskCardAdapter$onBindViewHolder$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
