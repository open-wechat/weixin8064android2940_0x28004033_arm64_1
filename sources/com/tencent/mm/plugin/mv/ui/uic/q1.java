package com.tencent.mm.plugin.mv.ui.uic;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class q1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s1 f142562d;

    public q1(s1 s1Var) {
        this.f142562d = s1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/uic/MusicMvLyricUIC$selectView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f142562d.G3();
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/uic/MusicMvLyricUIC$selectView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
