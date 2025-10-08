package i44;

import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import androidx.recyclerview.widget.h3;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f266759d;

    /* renamed from: e */
    public final /* synthetic */ k f266760e;

    public c(k kVar, ArrayList arrayList) {
        this.f266760e = kVar;
        this.f266759d = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList = this.f266759d;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            k kVar = this.f266760e;
            if (!zHasNext) {
                arrayList.clear();
                kVar.f266807l.remove(arrayList);
                return;
            }
            h3 h3Var = (h3) it.next();
            kVar.getClass();
            View view = h3Var.itemView;
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            kVar.f266810o.add(h3Var);
            viewPropertyAnimatorAnimate.scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setInterpolator(new DecelerateInterpolator()).setDuration(kVar.f7809c).setListener(new e(kVar, h3Var, view, viewPropertyAnimatorAnimate)).start();
        }
    }
}
