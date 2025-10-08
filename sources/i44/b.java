package i44;

import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.recyclerview.widget.h3;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f266745d;

    /* renamed from: e */
    public final /* synthetic */ k f266746e;

    public b(k kVar, ArrayList arrayList) {
        this.f266746e = kVar;
        this.f266745d = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList = this.f266745d;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            k kVar = this.f266746e;
            if (!zHasNext) {
                arrayList.clear();
                kVar.f266809n.remove(arrayList);
                return;
            }
            i iVar = (i) it.next();
            kVar.getClass();
            h3 h3Var = iVar.f266790a;
            View view = h3Var == null ? null : h3Var.itemView;
            h3 h3Var2 = iVar.f266791b;
            View view2 = h3Var2 != null ? h3Var2.itemView : null;
            ArrayList arrayList2 = kVar.f266813r;
            if (view != null) {
                ViewPropertyAnimator duration = view.animate().setDuration(kVar.f7812f);
                arrayList2.add(iVar.f266790a);
                duration.alpha(0.0f).setInterpolator(new AccelerateInterpolator()).setDuration(kVar.f7812f).setListener(new g(kVar, iVar, duration, view)).start();
            }
            if (view2 != null) {
                ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
                arrayList2.add(iVar.f266791b);
                viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setInterpolator(new DecelerateInterpolator()).setDuration(kVar.f7812f).alpha(1.0f).setListener(new h(kVar, iVar, viewPropertyAnimatorAnimate, view2)).start();
            }
        }
    }
}
