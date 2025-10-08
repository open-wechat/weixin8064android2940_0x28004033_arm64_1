package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import wq4.al2;

/* loaded from: classes2.dex */
public final class bk implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fl f125871d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f125872e;

    public bk(fl flVar, int i16) {
        this.f125871d = flVar;
        this.f125872e = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC$onCreate$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        fk2.i0 i0Var = fk2.i0.f230361a;
        fl flVar = this.f125871d;
        AppCompatActivity context = flVar.getActivity();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        sf2.j5 j5Var = flVar.G;
        BaseFinderFeed baseFinderFeed = j5Var instanceof BaseFinderFeed ? (BaseFinderFeed) j5Var : null;
        fk2.i0.h(i0Var, al2VarJ3, baseFinderFeed != null ? baseFinderFeed.getFeedObject() : null, 112, j42.j.a(ph5.b1.d(new oh5.l("feedActionType", 112))), 0, null, 48, null);
        AppCompatActivity activity = flVar.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(pg.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        pg.B3((pg) c1VarA, false, false, false, null, false, this.f125872e == 2, 31, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC$onCreate$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
