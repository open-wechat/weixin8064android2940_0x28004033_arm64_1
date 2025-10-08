package com.tencent.mm.xcompat.recyclerview.widget;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes14.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f201141d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f201142e;

    public g(q qVar, ArrayList arrayList) {
        this.f201142e = qVar;
        this.f201141d = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList = this.f201141d;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            q qVar = this.f201142e;
            if (!zHasNext) {
                arrayList.clear();
                qVar.f201237m.remove(arrayList);
                return;
            }
            p pVar = (p) it.next();
            y1 y1Var = pVar.f201225a;
            qVar.getClass();
            View view = y1Var.f201325d;
            int i16 = pVar.f201228d - pVar.f201226b;
            int i17 = pVar.f201229e - pVar.f201227c;
            if (i16 != 0) {
                view.animate().translationX(0.0f);
            }
            if (i17 != 0) {
                view.animate().translationY(0.0f);
            }
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            qVar.f201240p.add(y1Var);
            viewPropertyAnimatorAnimate.setDuration(qVar.f201087e).setListener(new l(qVar, y1Var, i16, view, i17, viewPropertyAnimatorAnimate)).start();
        }
    }
}
