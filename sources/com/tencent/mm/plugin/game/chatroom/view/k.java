package com.tencent.mm.plugin.game.chatroom.view;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ l f130783d;

    /* renamed from: e */
    public final /* synthetic */ ArrayList f130784e;

    public k(l lVar, ArrayList arrayList) {
        this.f130783d = lVar;
        this.f130784e = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l lVar = this.f130783d;
        ArrayList arrayList = lVar.f130803m;
        ArrayList arrayList2 = this.f130784e;
        if (arrayList.remove(arrayList2)) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                e eVar = (e) it.next();
                androidx.recyclerview.widget.h3 h3Var = eVar.f130666a;
                lVar.getClass();
                View itemView = h3Var.itemView;
                kotlin.jvm.internal.o.f(itemView, "itemView");
                int i16 = eVar.f130669d - eVar.f130667b;
                int i17 = eVar.f130670e - eVar.f130668c;
                if (i16 != 0) {
                    itemView.animate().translationX(0.0f);
                }
                if (i17 != 0) {
                    itemView.animate().translationY(0.0f);
                }
                lVar.f130806p.add(h3Var);
                ViewPropertyAnimator viewPropertyAnimatorAnimate = itemView.animate();
                viewPropertyAnimatorAnimate.setDuration(lVar.f7811e).setListener(new h(lVar, h3Var, i16, itemView, i17, viewPropertyAnimatorAnimate)).start();
            }
            arrayList2.clear();
        }
    }
}
