package i44;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.h3;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class s implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f266837d;

    /* renamed from: e */
    public final /* synthetic */ b0 f266838e;

    public s(b0 b0Var, ArrayList arrayList) {
        this.f266838e = b0Var;
        this.f266837d = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList = this.f266837d;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            b0 b0Var = this.f266838e;
            if (!zHasNext) {
                arrayList.clear();
                b0Var.f266754n.remove(arrayList);
                return;
            }
            z zVar = (z) it.next();
            b0Var.getClass();
            h3 h3Var = zVar.f266863a;
            View view = h3Var == null ? null : h3Var.itemView;
            h3 h3Var2 = zVar.f266864b;
            View view2 = h3Var2 != null ? h3Var2.itemView : null;
            ArrayList arrayList2 = b0Var.f266758r;
            if (view != null) {
                ViewPropertyAnimator duration = view.animate().setDuration(b0Var.f7812f);
                arrayList2.add(zVar.f266863a);
                duration.translationX(zVar.f266867e - zVar.f266865c);
                duration.translationY(zVar.f266868f - zVar.f266866d);
                duration.alpha(0.0f).setListener(new x(b0Var, zVar, duration, view)).start();
            }
            if (view2 != null) {
                ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
                arrayList2.add(zVar.f266864b);
                viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(b0Var.f7812f).alpha(1.0f).setListener(new y(b0Var, zVar, viewPropertyAnimatorAnimate, view2)).start();
            }
        }
    }
}
