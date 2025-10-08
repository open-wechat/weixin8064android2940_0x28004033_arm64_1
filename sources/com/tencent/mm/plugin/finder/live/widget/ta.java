package com.tencent.mm.plugin.finder.live.widget;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ta implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f113200d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ jb f113201e;

    public ta(Context context, jb jbVar) {
        this.f113200d = context;
        this.f113201e = jbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveChooseRolePanel$mAdapter$2$1$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Context context = this.f113200d;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            dz0.na naVar = (dz0.na) bv4.n0.c(dz0.na.class);
            Intent intent = new Intent();
            intent.putExtra("KEY_SOURCE", 1);
            jb jbVar = this.f113201e;
            intent.putExtra("KEY_REPORT_TO_SVR_SCENE", jbVar.f112179J.getInteger(3));
            intent.putExtra("KEY_REPORT_TO_SVR_TS", nt0.kc.a() - jbVar.f112179J.getLong(4));
            ((com.tencent.mm.plugin.finder.assist.j0) naVar).yc(activity, intent, 1);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveChooseRolePanel$mAdapter$2$1$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
