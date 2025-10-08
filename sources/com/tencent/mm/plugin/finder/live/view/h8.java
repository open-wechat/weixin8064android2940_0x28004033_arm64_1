package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes.dex */
public final class h8 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ m8 f109993d;

    public h8(m8 m8Var) {
        this.f109993d = m8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLiveMultiNoticeWidget$initView$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m8 m8Var = this.f109993d;
        m8Var.g(true);
        od2.p6 p6Var = m8Var.Q;
        if (p6Var != null) {
            LinkedList linkedList = p6Var.f318465f;
            if (linkedList != null) {
                linkedList.clear();
            }
            p6Var.notifyDataSetChanged();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLiveMultiNoticeWidget$initView$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
