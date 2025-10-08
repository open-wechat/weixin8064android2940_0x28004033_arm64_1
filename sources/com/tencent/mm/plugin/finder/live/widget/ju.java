package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ju implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ku f112233d;

    public ju(ku kuVar) {
        this.f112233d = kuVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveReplayGenWidget$showAndLoad$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ku kuVar = this.f112233d;
        kuVar.getClass();
        boolean zL = rg0.j1.u().l();
        Context context = kuVar.f111732d;
        if (zL) {
            boolean z16 = context instanceof i40.z;
            if (z16) {
                i40.z zVar = z16 ? (i40.z) context : null;
                if (zVar != null) {
                    zVar.U2(new fu(kuVar));
                }
            }
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context, 1, false);
            i1Var.f198461i = new gu(kuVar);
            i1Var.f198469q = new hu(kuVar);
            i1Var.u();
        } else {
            tw4.u7.l(context);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveReplayGenWidget$showAndLoad$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
