package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f7873d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f7874e;

    public q(z zVar, ArrayList arrayList) {
        this.f7874e = zVar;
        this.f7873d = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList = this.f7873d;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            z zVar = this.f7874e;
            if (!zHasNext) {
                arrayList.clear();
                zVar.f7992n.remove(arrayList);
                return;
            }
            x xVar = (x) it.next();
            zVar.getClass();
            h3 h3Var = xVar.f7963a;
            View view = h3Var == null ? null : h3Var.itemView;
            h3 h3Var2 = xVar.f7964b;
            View view2 = h3Var2 != null ? h3Var2.itemView : null;
            ArrayList arrayList2 = zVar.f7996r;
            if (view != null) {
                ViewPropertyAnimator duration = view.animate().setDuration(zVar.f7812f);
                arrayList2.add(xVar.f7963a);
                duration.translationX(xVar.f7967e - xVar.f7965c);
                duration.translationY(xVar.f7968f - xVar.f7966d);
                duration.alpha(0.0f).setListener(new v(zVar, xVar, duration, view)).start();
            }
            if (view2 != null) {
                ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
                arrayList2.add(xVar.f7964b);
                viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(zVar.f7812f).alpha(1.0f).setListener(new w(zVar, xVar, viewPropertyAnimatorAnimate, view2)).start();
            }
        }
    }
}
