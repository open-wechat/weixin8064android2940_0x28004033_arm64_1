package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import wq4.f14;
import wq4.nj1;

/* loaded from: classes3.dex */
public final class bi implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nj1 f111344d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di f111345e;

    public bi(nj1 nj1Var, di diVar) {
        this.f111344d = nj1Var;
        this.f111345e = diVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveFansTaskWidget$setContent$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderJumpInfo finderJumpInfo = (FinderJumpInfo) this.f111344d.getCustom(12);
        if (finderJumpInfo != null) {
            dz0.pa paVar = (dz0.pa) bv4.n0.c(dz0.pa.class);
            Context context = this.f111345e.f111580p.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            f14 f14Var = new f14();
            f14Var.set(1, finderJumpInfo);
            ((dz0.d2) paVar).fa(context, f14Var, null, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansTaskWidget$setContent$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
