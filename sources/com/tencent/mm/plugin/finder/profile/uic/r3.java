package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class r3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g4 f117272d;

    public r3(g4 g4Var) {
        this.f117272d = g4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/uic/FinderProfileEduUIC$onCreateAfter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g4 g4Var = this.f117272d;
        g4Var.K3().toggle();
        g4.B3(g4Var);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_WXPROFILE_ENTRY_EDU_INT_SYNC, 1);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileEduUIC$onCreateAfter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
