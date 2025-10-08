package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import wq4.it3;

/* loaded from: classes.dex */
public final class x2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l3 f108941d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderJumpInfo f108942e;

    public x2(l3 l3Var, FinderJumpInfo finderJumpInfo) {
        this.f108941d = l3Var;
        this.f108942e = finderJumpInfo;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorAfterPlugin$showBottomLink$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        Context context = this.f108941d.f3734d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        it3 it3Var = new it3();
        it3Var.set(1, Boolean.TRUE);
        FinderJumpInfo info = this.f108942e;
        kotlin.jvm.internal.o.g(info, "info");
        y42.t2 t2Var = y42.t2.f429717a;
        y42.l0 l0Var = new y42.l0(info);
        l0Var.f429611c = it3Var;
        y42.t2.g(t2Var, context, l0Var, 0, null, 8, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorAfterPlugin$showBottomLink$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
