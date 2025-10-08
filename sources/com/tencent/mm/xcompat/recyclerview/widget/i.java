package com.tencent.mm.xcompat.recyclerview.widget;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes14.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f201164d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f201165e;

    public i(q qVar, ArrayList arrayList) {
        this.f201165e = qVar;
        this.f201164d = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList = this.f201164d;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            q qVar = this.f201165e;
            if (!zHasNext) {
                arrayList.clear();
                qVar.f201236l.remove(arrayList);
                return;
            }
            y1 y1Var = (y1) it.next();
            qVar.getClass();
            View view = y1Var.f201325d;
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            qVar.f201239o.add(y1Var);
            viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(qVar.f201085c).setListener(new k(qVar, y1Var, view, viewPropertyAnimatorAnimate)).start();
        }
    }
}
