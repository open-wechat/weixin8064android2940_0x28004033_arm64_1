package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class wq implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yq f128215d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f128216e;

    public wq(yq yqVar, int i16) {
        this.f128215d = yqVar;
        this.f128216e = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderLongVideoShareUIC$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AppCompatActivity activity = this.f128215d.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(pg.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        pg.B3((pg) c1VarA, false, false, false, null, this.f128216e == 2, false, 47, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderLongVideoShareUIC$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
