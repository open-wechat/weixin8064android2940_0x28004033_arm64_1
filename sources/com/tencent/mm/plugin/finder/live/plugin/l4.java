package com.tencent.mm.plugin.finder.live.plugin;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class l4 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ t4 f107276d;

    public l4(t4 t4Var) {
        this.f107276d = t4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) throws JSONException {
        kotlin.jvm.internal.o.g(animation, "animation");
        t4 t4Var = this.f107276d;
        t4.t1(t4Var, false);
        com.tencent.mm.plugin.finder.live.widget.qv qvVar = t4Var.f108359q1;
        ArrayList arrayList = qvVar.f112964e;
        arrayList.clear();
        arrayList.add(com.tencent.mm.plugin.finder.live.widget.qv.f112959i);
        j92.c cVar = j92.c.f278649a;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(j92.c.f278650b);
        arrayList.addAll(arrayList2);
        qvVar.c(qb2.nc.f334706r);
        qvVar.f112963d.notifyDataSetChanged();
        qvVar.f112960a.setVisibility(0);
        ah0.v.V(new com.tencent.mm.plugin.finder.live.widget.pv(qvVar));
    }
}
