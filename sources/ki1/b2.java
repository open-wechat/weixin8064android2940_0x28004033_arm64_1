package ki1;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.h3;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class b2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f289694d;

    /* renamed from: e */
    public final /* synthetic */ k2 f289695e;

    public b2(k2 k2Var, ArrayList arrayList) {
        this.f289695e = k2Var;
        this.f289694d = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList = this.f289694d;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            k2 k2Var = this.f289695e;
            if (!zHasNext) {
                arrayList.clear();
                k2Var.f289792l.remove(arrayList);
                return;
            }
            h3 h3Var = (h3) it.next();
            k2Var.getClass();
            View view = h3Var.itemView;
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            k2Var.f289795o.add(h3Var);
            viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(k2Var.f7809c).setListener(new d2(k2Var, h3Var, view, viewPropertyAnimatorAnimate)).start();
        }
    }
}
