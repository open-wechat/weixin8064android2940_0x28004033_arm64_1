package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.content.Context;
import android.view.View;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class y4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f115089d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m5 f115090e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ug2.j0 f115091f;

    public y4(c75.s0 s0Var, m5 m5Var, ug2.j0 j0Var) {
        this.f115089d = s0Var;
        this.f115090e = m5Var;
        this.f115091f = j0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/SpecialColumnListConvert$checkMoreEntranceShow$moreEntranceClick$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c75.s0 s0Var = this.f115089d;
        Context context = s0Var.f20431e;
        MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
        ug2.j0 j0Var = this.f115091f;
        if (mMActivity != null) {
            ((rg2.v) d05.z.f207384a.a(mMActivity).a(rg2.v.class)).D3(j0Var.f372855d.f407005p);
        }
        this.f115090e.q(s0Var, j0Var.f372855d.f406996d, false);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/SpecialColumnListConvert$checkMoreEntranceShow$moreEntranceClick$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
