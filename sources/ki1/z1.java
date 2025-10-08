package ki1;

import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.recyclerview.widget.h3;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class z1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f289899d;

    /* renamed from: e */
    public final /* synthetic */ k2 f289900e;

    public z1(k2 k2Var, ArrayList arrayList) {
        this.f289900e = k2Var;
        this.f289899d = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList = this.f289899d;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            k2 k2Var = this.f289900e;
            if (!zHasNext) {
                arrayList.clear();
                k2Var.f289793m.remove(arrayList);
                return;
            }
            j2 j2Var = (j2) it.next();
            h3 h3Var = j2Var.f289776a;
            k2Var.getClass();
            View view = h3Var.itemView;
            int i16 = j2Var.f289779d - j2Var.f289777b;
            int i17 = j2Var.f289780e - j2Var.f289778c;
            if (i16 != 0) {
                view.animate().translationX(0.0f);
            }
            if (i17 != 0) {
                view.animate().translationY(0.0f);
            }
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            k2Var.f289796p.add(h3Var);
            viewPropertyAnimatorAnimate.setInterpolator(new AccelerateDecelerateInterpolator()).setDuration(k2Var.f7811e).setListener(new e2(k2Var, h3Var, i16, view, i17, viewPropertyAnimatorAnimate)).start();
        }
    }
}
