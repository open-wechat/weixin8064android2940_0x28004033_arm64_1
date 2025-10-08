package ki1;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.h3;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class a2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f289689d;

    /* renamed from: e */
    public final /* synthetic */ k2 f289690e;

    public a2(k2 k2Var, ArrayList arrayList) {
        this.f289690e = k2Var;
        this.f289689d = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList = this.f289689d;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            k2 k2Var = this.f289690e;
            if (!zHasNext) {
                arrayList.clear();
                k2Var.f289794n.remove(arrayList);
                return;
            }
            h2 h2Var = (h2) it.next();
            k2Var.getClass();
            h3 h3Var = h2Var.f289745a;
            View view = h3Var == null ? null : h3Var.itemView;
            h3 h3Var2 = h2Var.f289746b;
            View view2 = h3Var2 != null ? h3Var2.itemView : null;
            ArrayList arrayList2 = k2Var.f289798r;
            if (view != null) {
                ViewPropertyAnimator duration = view.animate().setDuration(k2Var.f7812f);
                arrayList2.add(h2Var.f289745a);
                duration.translationX(h2Var.f289749e - h2Var.f289747c);
                duration.translationY(h2Var.f289750f - h2Var.f289748d);
                duration.alpha(0.0f).setListener(new f2(k2Var, h2Var, duration, view)).start();
            }
            if (view2 != null) {
                ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
                arrayList2.add(h2Var.f289746b);
                viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(k2Var.f7812f).alpha(1.0f).setListener(new g2(k2Var, h2Var, viewPropertyAnimatorAnimate, view2)).start();
            }
        }
    }
}
