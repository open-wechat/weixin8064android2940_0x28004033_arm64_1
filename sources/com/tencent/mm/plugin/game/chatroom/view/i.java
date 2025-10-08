package com.tencent.mm.plugin.game.chatroom.view;

import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ l f130741d;

    /* renamed from: e */
    public final /* synthetic */ ArrayList f130742e;

    public i(l lVar, ArrayList arrayList) {
        this.f130741d = lVar;
        this.f130742e = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l lVar = this.f130741d;
        ArrayList arrayList = lVar.f130802l;
        ArrayList arrayList2 = this.f130742e;
        if (arrayList.remove(arrayList2)) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                androidx.recyclerview.widget.h3 h3Var = (androidx.recyclerview.widget.h3) it.next();
                kotlin.jvm.internal.o.d(h3Var);
                lVar.getClass();
                o1 o1Var = (o1) lVar;
                ViewPropertyAnimator viewPropertyAnimatorAnimate = h3Var.itemView.animate();
                viewPropertyAnimatorAnimate.translationY(0.0f);
                viewPropertyAnimatorAnimate.alpha(1.0f);
                viewPropertyAnimatorAnimate.setDuration(o1Var.f7809c);
                viewPropertyAnimatorAnimate.setInterpolator(viewPropertyAnimatorAnimate.getInterpolator());
                viewPropertyAnimatorAnimate.setListener(new c(o1Var, h3Var));
                viewPropertyAnimatorAnimate.setStartDelay(Math.abs((h3Var.getAdapterPosition() * o1Var.f7809c) / 4));
                viewPropertyAnimatorAnimate.start();
                lVar.f130805o.add(h3Var);
            }
            arrayList2.clear();
        }
    }
}
