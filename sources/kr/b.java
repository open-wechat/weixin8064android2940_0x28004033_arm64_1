package kr;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.h3;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f293653d;

    /* renamed from: e */
    public final /* synthetic */ k f293654e;

    public b(k kVar, ArrayList arrayList) {
        this.f293654e = kVar;
        this.f293653d = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList = this.f293653d;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            k kVar = this.f293654e;
            if (!zHasNext) {
                arrayList.clear();
                kVar.f293697n.remove(arrayList);
                return;
            }
            i iVar = (i) it.next();
            kVar.getClass();
            h3 h3Var = iVar.f293679a;
            View view = h3Var == null ? null : h3Var.itemView;
            h3 h3Var2 = iVar.f293680b;
            View view2 = h3Var2 != null ? h3Var2.itemView : null;
            ArrayList arrayList2 = kVar.f293701r;
            if (view != null) {
                ViewPropertyAnimator duration = view.animate().setDuration(kVar.f7812f);
                arrayList2.add(iVar.f293679a);
                duration.translationX(iVar.f293683e - iVar.f293681c);
                duration.translationY(iVar.f293684f - iVar.f293682d);
                duration.alpha(0.0f).setListener(new g(kVar, iVar, duration, view)).start();
            }
            if (view2 != null) {
                ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
                arrayList2.add(iVar.f293680b);
                viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(kVar.f7812f).alpha(1.0f).setListener(new h(kVar, iVar, viewPropertyAnimatorAnimate, view2)).start();
            }
        }
    }
}
