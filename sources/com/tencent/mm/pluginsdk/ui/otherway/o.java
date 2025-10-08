package com.tencent.mm.pluginsdk.ui.otherway;

import android.view.View;
import com.tencent.mm.ui.widget.dialog.o3;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class o implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f180550d;

    public o(t tVar) {
        this.f180550d = tVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/otherway/BottomSheetOpenWayEnhance$showMoreOpenWay$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o3 o3Var = this.f180550d.f180572h;
        if (o3Var != null) {
            o3Var.z();
        }
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/otherway/BottomSheetOpenWayEnhance$showMoreOpenWay$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
