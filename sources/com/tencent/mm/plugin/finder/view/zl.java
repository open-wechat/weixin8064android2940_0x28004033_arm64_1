package com.tencent.mm.plugin.finder.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class zl implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ am f125438d;

    public zl(am amVar) {
        this.f125438d = amVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/GameTeamCoinNoteBottomPage$getView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f125438d.d();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/GameTeamCoinNoteBottomPage$getView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
