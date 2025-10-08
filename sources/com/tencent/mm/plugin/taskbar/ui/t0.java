package com.tencent.mm.plugin.taskbar.ui;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.h3;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class t0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f162818d;

    /* renamed from: e */
    public final /* synthetic */ d1 f162819e;

    public t0(d1 d1Var, ArrayList arrayList) {
        this.f162819e = d1Var;
        this.f162818d = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList = this.f162818d;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            d1 d1Var = this.f162819e;
            if (!zHasNext) {
                arrayList.clear();
                d1Var.f162690m.remove(arrayList);
                return;
            }
            c1 c1Var = (c1) it.next();
            h3 h3Var = c1Var.f162675a;
            d1Var.getClass();
            View view = h3Var.itemView;
            int i16 = c1Var.f162678d - c1Var.f162676b;
            int i17 = c1Var.f162679e - c1Var.f162677c;
            if (i16 != 0) {
                view.animate().translationX(0.0f);
            }
            if (i17 != 0) {
                view.animate().translationY(0.0f);
            }
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            d1Var.f162693p.add(h3Var);
            viewPropertyAnimatorAnimate.setDuration(d1Var.f7811e).setListener(new y0(d1Var, h3Var, i16, view, i17, viewPropertyAnimatorAnimate)).start();
        }
    }
}
