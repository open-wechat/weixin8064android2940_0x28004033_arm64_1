package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import wq4.x51;

/* loaded from: classes2.dex */
public final class ba implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveHistoryUI f103964d;

    /* renamed from: e */
    public final /* synthetic */ x51 f103965e;

    public ba(FinderLiveHistoryUI finderLiveHistoryUI, x51 x51Var) {
        this.f103964d = finderLiveHistoryUI;
        this.f103965e = x51Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderLiveHistoryUI$RecyclerAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bv4.m mVarC = bv4.n0.c(dz0.na.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        AppCompatActivity context = this.f103964d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        x51 x51Var = this.f103965e;
        ((com.tencent.mm.plugin.finder.assist.j0) ((dz0.na) mVarC)).qc(null, context, x51Var.getLong(0), x51Var.getLong(1), "", null, "", null, "");
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveHistoryUI$RecyclerAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
