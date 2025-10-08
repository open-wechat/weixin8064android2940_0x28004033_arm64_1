package oh1;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.h3;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class n implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f319564d;

    /* renamed from: e */
    public final /* synthetic */ q f319565e;

    public n(ArrayList arrayList, q qVar) {
        this.f319564d = arrayList;
        this.f319565e = qVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.f319564d;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            q qVar = this.f319565e;
            if (!zHasNext) {
                arrayList.clear();
                qVar.f319576l.remove(arrayList);
                return;
            }
            Object next = it.next();
            kotlin.jvm.internal.o.f(next, "next(...)");
            h3 h3Var = (h3) next;
            qVar.getClass();
            View itemView = h3Var.itemView;
            kotlin.jvm.internal.o.f(itemView, "itemView");
            ViewPropertyAnimator viewPropertyAnimatorAnimate = itemView.animate();
            qVar.f319579o.add(h3Var);
            viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(qVar.f7809c).setListener(new e(qVar, h3Var, itemView, viewPropertyAnimatorAnimate)).start();
        }
    }
}
