package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class vg implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public static final vg f105037d = new vg();

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/FinderLiveForMiniAppLauncher$showHalfDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = ah.f100398b;
        if (i1Var != null) {
            i1Var.t();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/FinderLiveForMiniAppLauncher$showHalfDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
