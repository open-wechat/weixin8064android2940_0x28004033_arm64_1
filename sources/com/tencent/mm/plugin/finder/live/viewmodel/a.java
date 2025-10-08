package com.tencent.mm.plugin.finder.live.viewmodel;

import android.view.View;
import java.util.ArrayList;
import wq4.m86;

/* loaded from: classes.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f110457d;

    public a(b bVar) {
        this.f110457d = bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/viewmodel/FinderGameFinishUIC$initViews$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b bVar = this.f110457d;
        m86 m86Var = bVar.f110500i;
        if (m86Var != null && (string = m86Var.getString(0)) != null) {
            ah0.z.a(np2.b.f313277b, "AUTH_ERROR_4", false, null, null, false, false, null, 124, null);
            com.tencent.mm.sdk.platformtools.m2.j(bVar.f110495d, "returnBack -4", null);
            com.tencent.mm.plugin.finder.assist.a8.f96521a.e(-4, string);
        }
        bVar.getActivity().finish();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/viewmodel/FinderGameFinishUIC$initViews$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
