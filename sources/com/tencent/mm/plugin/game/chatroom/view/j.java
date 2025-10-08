package com.tencent.mm.plugin.game.chatroom.view;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class j implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ l f130771d;

    /* renamed from: e */
    public final /* synthetic */ ArrayList f130772e;

    public j(l lVar, ArrayList arrayList) {
        this.f130771d = lVar;
        this.f130772e = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l lVar = this.f130771d;
        ArrayList arrayList = lVar.f130804n;
        ArrayList arrayList2 = this.f130772e;
        if (arrayList.remove(arrayList2)) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                b bVar = (b) it.next();
                kotlin.jvm.internal.o.d(bVar);
                lVar.getClass();
                androidx.recyclerview.widget.h3 h3Var = bVar.f130621a;
                View view = h3Var != null ? h3Var.itemView : null;
                androidx.recyclerview.widget.h3 h3Var2 = bVar.f130622b;
                View view2 = h3Var2 != null ? h3Var2.itemView : null;
                ArrayList arrayList3 = lVar.f130808r;
                if (view != null) {
                    if (h3Var != null) {
                        arrayList3.add(h3Var);
                    }
                    ViewPropertyAnimator duration = view.animate().setDuration(lVar.f7812f);
                    kotlin.jvm.internal.o.f(duration, "setDuration(...)");
                    duration.translationX(bVar.f130625e - bVar.f130623c);
                    duration.translationY(bVar.f130626f - bVar.f130624d);
                    duration.alpha(0.0f).setListener(new f(lVar, bVar, duration, view)).start();
                }
                if (view2 != null) {
                    androidx.recyclerview.widget.h3 h3Var3 = bVar.f130622b;
                    if (h3Var3 != null) {
                        arrayList3.add(h3Var3);
                    }
                    ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
                    viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(lVar.f7812f).alpha(1.0f).setListener(new g(lVar, bVar, viewPropertyAnimatorAnimate, view2)).start();
                }
            }
            arrayList2.clear();
        }
    }
}
