package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f7892d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f7893e;

    public r(z zVar, ArrayList arrayList) {
        this.f7893e = zVar;
        this.f7892d = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList = this.f7892d;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            z zVar = this.f7893e;
            if (!zHasNext) {
                arrayList.clear();
                zVar.f7990l.remove(arrayList);
                return;
            }
            h3 h3Var = (h3) it.next();
            zVar.getClass();
            View view = h3Var.itemView;
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            zVar.f7993o.add(h3Var);
            viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(zVar.f7809c).setListener(new t(zVar, h3Var, view, viewPropertyAnimatorAnimate)).start();
        }
    }
}
