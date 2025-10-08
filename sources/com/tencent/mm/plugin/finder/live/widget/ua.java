package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;
import wq4.k91;

/* loaded from: classes.dex */
public final class ua implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jb f113295d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k91 f113296e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ va f113297f;

    public ua(jb jbVar, k91 k91Var, va vaVar) {
        this.f113295d = jbVar;
        this.f113296e = k91Var;
        this.f113297f = vaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveChooseRolePanel$mAdapter$2$1$onBindViewHolder$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f113295d.R = this.f113296e.getInteger(2);
        this.f113297f.notifyDataSetChanged();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveChooseRolePanel$mAdapter$2$1$onBindViewHolder$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
