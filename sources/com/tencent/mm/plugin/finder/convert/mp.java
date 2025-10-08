package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class mp implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98349d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sf2.r1 f98350e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ pp f98351f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f98352g;

    public mp(c75.s0 s0Var, sf2.r1 r1Var, pp ppVar, int i16) {
        this.f98349d = s0Var;
        this.f98350e = r1Var;
        this.f98351f = ppVar;
        this.f98352g = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderNewStyle2BigCardConvert$setSeeLaterLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        we2.u0 u0Var = we2.u0.f391426a;
        Context context = this.f98349d.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        sf2.r1 r1Var = this.f98350e;
        u0Var.e(context, r1Var.getItemId(), r1Var.c0(), (24 & 8) != 0 ? false : false, (24 & 16) != 0 ? null : null, (24 & 32) != 0 ? null : new kp(this.f98350e, this.f98351f, this.f98352g, this.f98349d, null), (24 & 64) != 0 ? null : new lp(null));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderNewStyle2BigCardConvert$setSeeLaterLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
