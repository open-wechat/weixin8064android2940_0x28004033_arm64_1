package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class n1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f107496d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l3 f107497e;

    public n1(kotlin.jvm.internal.h0 h0Var, l3 l3Var) {
        this.f107496d = h0Var;
        this.f107497e = l3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorAfterPlugin$configThankGuidePanelByCurrentDataUnit$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderJumpInfo finderJumpInfo = (FinderJumpInfo) this.f107496d.f292782d;
        if (finderJumpInfo != null) {
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            Context context = this.f107497e.f3734d.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            y42.t2 t2Var = y42.t2.f429717a;
            y42.l0 l0Var = new y42.l0(finderJumpInfo);
            l0Var.f429624n = 0;
            y42.t2.g(t2Var, context, l0Var, 0, null, 8, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorAfterPlugin$configThankGuidePanelByCurrentDataUnit$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
