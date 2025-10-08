package com.tencent.mm.plugin.finder.activity.uic;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class m implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f96418d;

    public m(o oVar) {
        this.f96418d = oVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/uic/FinderActivityHeaderInfoUIC$showBottomSheet$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o9.i iVar = this.f96418d.M;
        if (iVar != null) {
            iVar.hide();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/uic/FinderActivityHeaderInfoUIC$showBottomSheet$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
