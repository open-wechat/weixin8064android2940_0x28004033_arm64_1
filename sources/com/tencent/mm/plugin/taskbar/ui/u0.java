package com.tencent.mm.plugin.taskbar.ui;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.h3;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class u0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f162822d;

    /* renamed from: e */
    public final /* synthetic */ d1 f162823e;

    public u0(d1 d1Var, ArrayList arrayList) {
        this.f162823e = d1Var;
        this.f162822d = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList = this.f162822d;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            d1 d1Var = this.f162823e;
            if (!zHasNext) {
                arrayList.clear();
                d1Var.f162691n.remove(arrayList);
                return;
            }
            b1 b1Var = (b1) it.next();
            d1Var.getClass();
            h3 h3Var = b1Var.f162660a;
            View view = h3Var == null ? null : h3Var.itemView;
            h3 h3Var2 = b1Var.f162661b;
            View view2 = h3Var2 != null ? h3Var2.itemView : null;
            ArrayList arrayList2 = d1Var.f162695r;
            if (view != null) {
                ViewPropertyAnimator duration = view.animate().setDuration(d1Var.f7812f);
                arrayList2.add(b1Var.f162660a);
                duration.translationX(b1Var.f162664e - b1Var.f162662c);
                duration.translationY(b1Var.f162665f - b1Var.f162663d);
                duration.alpha(0.0f).setListener(new z0(d1Var, b1Var, duration, view)).start();
            }
            if (view2 != null) {
                ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
                arrayList2.add(b1Var.f162661b);
                viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(d1Var.f7812f).alpha(1.0f).setListener(new a1(d1Var, b1Var, viewPropertyAnimatorAnimate, view2)).start();
            }
        }
    }
}
