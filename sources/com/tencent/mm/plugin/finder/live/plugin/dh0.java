package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class dh0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ hh0 f106386d;

    public dh0(hh0 hh0Var) {
        this.f106386d = hh0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorOnlyAudioModePlugin$mount$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC;
        yc2.q3 q3Var = yc2.q3.R1;
        lf0.g gVar = new lf0.g();
        gVar.h("type", "2");
        gVar.h("operate_way", "2");
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        yc2.p0.Ma(p0Var, q3Var, wk5.i0.r(string, ",", ";", false), 0L, null, null, null, null, null, 252, null);
        this.f106386d.u1(false);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorOnlyAudioModePlugin$mount$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
