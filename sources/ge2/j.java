package ge2;

import android.view.View;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import com.tencent.mm.plugin.finder.live.widget.d0;
import com.tencent.mm.plugin.finder.live.widget.qy;
import java.util.ArrayList;
import wq4.j76;
import wq4.ry1;
import y62.da;
import y62.ta;

/* loaded from: classes.dex */
public final class j implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f237747d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ry1 f237748e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j76 f237749f;

    public j(l lVar, ry1 ry1Var, j76 j76Var) {
        this.f237747d = lVar;
        this.f237748e = ry1Var;
        this.f237749f = j76Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        qy qyVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/adapters/FinderLiveTaskCardAdapter$onBindViewHolder$7$1$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        da daVar = ta.f431769x;
        l lVar = this.f237747d;
        tb2.e liveRoomData = lVar.f237751d.getLiveRoomData();
        ry1 ry1Var = this.f237748e;
        String string = ry1Var.getString(0);
        j76 j76Var = this.f237749f;
        daVar.a(liveRoomData, 2, 5, string, Integer.valueOf(j76Var.getInteger(1)));
        LiveMutableData liveMutableData = (LiveMutableData) ((oh5.n) lVar.f237752e).getValue();
        if (liveMutableData != null) {
            String string2 = ry1Var.getString(0);
            if (string2 == null) {
                string2 = "";
            }
            liveMutableData.postValue(new oh5.l(j76Var, string2));
        }
        ta taVar = (ta) lVar.f237751d.controller(ta.class);
        if (taVar != null && (qyVar = taVar.f431771n) != null) {
            d0.h(qyVar, false, 1, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/adapters/FinderLiveTaskCardAdapter$onBindViewHolder$7$1$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
