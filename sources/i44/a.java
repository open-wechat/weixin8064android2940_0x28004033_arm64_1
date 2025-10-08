package i44;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.h3;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f266738d;

    /* renamed from: e */
    public final /* synthetic */ k f266739e;

    public a(k kVar, ArrayList arrayList) {
        this.f266739e = kVar;
        this.f266738d = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList = this.f266738d;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            k kVar = this.f266739e;
            if (!zHasNext) {
                arrayList.clear();
                kVar.f266808m.remove(arrayList);
                return;
            }
            j jVar = (j) it.next();
            h3 h3Var = jVar.f266797a;
            kVar.getClass();
            View view = h3Var.itemView;
            int i16 = jVar.f266800d - jVar.f266798b;
            int i17 = jVar.f266801e - jVar.f266799c;
            if (i16 != 0) {
                view.animate().translationX(0.0f);
            }
            if (i17 != 0) {
                view.animate().translationY(0.0f);
            }
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            kVar.f266811p.add(h3Var);
            viewPropertyAnimatorAnimate.setDuration(kVar.f7811e).setListener(new f(kVar, h3Var, i16, view, i17, viewPropertyAnimatorAnimate)).start();
        }
    }
}
