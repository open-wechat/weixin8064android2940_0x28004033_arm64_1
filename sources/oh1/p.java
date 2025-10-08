package oh1;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.h3;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class p implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f319568d;

    /* renamed from: e */
    public final /* synthetic */ q f319569e;

    public p(ArrayList arrayList, q qVar) {
        this.f319568d = arrayList;
        this.f319569e = qVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.f319568d;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            q qVar = this.f319569e;
            if (!zHasNext) {
                arrayList.clear();
                qVar.f319577m.remove(arrayList);
                return;
            }
            Object next = it.next();
            kotlin.jvm.internal.o.f(next, "next(...)");
            d dVar = (d) next;
            qVar.getClass();
            h3 holder = dVar.f319531a;
            kotlin.jvm.internal.o.g(holder, "holder");
            View itemView = holder.itemView;
            kotlin.jvm.internal.o.f(itemView, "itemView");
            int i16 = dVar.f319534d - dVar.f319532b;
            int i17 = dVar.f319535e - dVar.f319533c;
            if (i16 != 0) {
                itemView.animate().translationX(0.0f);
            }
            if (i17 != 0) {
                itemView.animate().translationY(0.0f);
            }
            ViewPropertyAnimator viewPropertyAnimatorAnimate = itemView.animate();
            qVar.f319580p.add(holder);
            viewPropertyAnimatorAnimate.setDuration(qVar.f7811e).setListener(new l(qVar, holder, i16, itemView, i17, viewPropertyAnimatorAnimate)).start();
        }
    }
}
