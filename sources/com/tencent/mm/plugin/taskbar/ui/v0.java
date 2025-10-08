package com.tencent.mm.plugin.taskbar.ui;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.h3;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class v0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f162827d;

    /* renamed from: e */
    public final /* synthetic */ d1 f162828e;

    public v0(d1 d1Var, ArrayList arrayList) {
        this.f162828e = d1Var;
        this.f162827d = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList = this.f162827d;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            d1 d1Var = this.f162828e;
            if (!zHasNext) {
                arrayList.clear();
                d1Var.f162689l.remove(arrayList);
                return;
            }
            h3 h3Var = (h3) it.next();
            d1Var.getClass();
            View view = h3Var.itemView;
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            d1Var.f162692o.add(h3Var);
            viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(d1Var.f7809c).setListener(new x0(d1Var, h3Var, view, viewPropertyAnimatorAnimate)).start();
        }
    }
}
