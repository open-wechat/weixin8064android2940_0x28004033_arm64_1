package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f7866d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f7867e;

    public p(z zVar, ArrayList arrayList) {
        this.f7867e = zVar;
        this.f7866d = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList = this.f7866d;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            z zVar = this.f7867e;
            if (!zHasNext) {
                arrayList.clear();
                zVar.f7991m.remove(arrayList);
                return;
            }
            y yVar = (y) it.next();
            h3 h3Var = yVar.f7975a;
            zVar.getClass();
            View view = h3Var.itemView;
            int i16 = yVar.f7978d - yVar.f7976b;
            int i17 = yVar.f7979e - yVar.f7977c;
            if (i16 != 0) {
                view.animate().translationX(0.0f);
            }
            if (i17 != 0) {
                view.animate().translationY(0.0f);
            }
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            zVar.f7994p.add(h3Var);
            viewPropertyAnimatorAnimate.setDuration(zVar.f7811e).setListener(new u(zVar, h3Var, i16, view, i17, viewPropertyAnimatorAnimate)).start();
        }
    }
}
