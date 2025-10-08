package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class i40 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ k40 f112055d;

    public i40(k40 k40Var) {
        this.f112055d = k40Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveVoiceRoomModeBtnWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((y92.p2) ((oh5.n) this.f112055d.f112297f).getValue()).u();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveVoiceRoomModeBtnWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
