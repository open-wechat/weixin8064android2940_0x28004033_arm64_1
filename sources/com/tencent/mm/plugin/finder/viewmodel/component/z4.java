package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class z4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c5 f128449d;

    public z4(c5 c5Var) {
        this.f128449d = c5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderAtManagerHeaderUIC$initView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        e eVar = this.f128449d.f125945m;
        if (eVar == null) {
            kotlin.jvm.internal.o.o("stateMachine");
            throw null;
        }
        int iOrdinal = eVar.f126165c.ordinal();
        if (iOrdinal == 0 || iOrdinal == 4) {
            eVar.d(true);
            eVar.c(d.f126046e);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.AtFeedSelectStateMachine", "enterSelect transition error! state:" + eVar.f126165c, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderAtManagerHeaderUIC$initView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
