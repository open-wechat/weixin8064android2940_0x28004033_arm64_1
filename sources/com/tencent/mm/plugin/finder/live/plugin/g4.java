package com.tencent.mm.plugin.finder.live.plugin;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class g4 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ t4 f106708d;

    public g4(t4 t4Var) {
        this.f106708d = t4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) throws JSONException {
        kotlin.jvm.internal.o.g(animation, "animation");
        t4 t4Var = this.f106708d;
        t4.t1(t4Var, false);
        com.tencent.mm.plugin.finder.live.widget.id idVar = t4Var.f108357p1;
        ArrayList arrayList = idVar.f112083e;
        if (arrayList.isEmpty()) {
            i92.c cVar = i92.c.f268578a;
            ArrayList arrayList2 = new ArrayList();
            List list = i92.c.f268579b;
            arrayList2.addAll(list);
            if (!arrayList2.isEmpty()) {
                arrayList.add(com.tencent.mm.plugin.finder.live.widget.id.f112078i);
                ArrayList arrayList3 = new ArrayList();
                arrayList3.addAll(list);
                arrayList.addAll(arrayList3);
            }
        }
        idVar.c(qb2.nc.f334705q);
        idVar.f112082d.notifyDataSetChanged();
        idVar.f112079a.setVisibility(0);
        ah0.v.V(new com.tencent.mm.plugin.finder.live.widget.hd(idVar));
    }
}
