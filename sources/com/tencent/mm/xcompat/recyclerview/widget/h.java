package com.tencent.mm.xcompat.recyclerview.widget;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes14.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f201161d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f201162e;

    public h(q qVar, ArrayList arrayList) {
        this.f201162e = qVar;
        this.f201161d = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList = this.f201161d;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            q qVar = this.f201162e;
            if (!zHasNext) {
                arrayList.clear();
                qVar.f201238n.remove(arrayList);
                return;
            }
            o oVar = (o) it.next();
            qVar.getClass();
            y1 y1Var = oVar.f201218a;
            View view = y1Var == null ? null : y1Var.f201325d;
            y1 y1Var2 = oVar.f201219b;
            View view2 = y1Var2 != null ? y1Var2.f201325d : null;
            ArrayList arrayList2 = qVar.f201242r;
            long j16 = qVar.f201088f;
            if (view != null) {
                ViewPropertyAnimator duration = view.animate().setDuration(j16);
                arrayList2.add(oVar.f201218a);
                duration.translationX(oVar.f201222e - oVar.f201220c);
                duration.translationY(oVar.f201223f - oVar.f201221d);
                duration.alpha(0.0f).setListener(new m(qVar, oVar, duration, view)).start();
            }
            if (view2 != null) {
                ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
                arrayList2.add(oVar.f201219b);
                viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(j16).alpha(1.0f).setListener(new n(qVar, oVar, viewPropertyAnimatorAnimate, view2)).start();
            }
        }
    }
}
