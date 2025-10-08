package kr;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.h3;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f293651d;

    /* renamed from: e */
    public final /* synthetic */ k f293652e;

    public a(k kVar, ArrayList arrayList) {
        this.f293652e = kVar;
        this.f293651d = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList = this.f293651d;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            k kVar = this.f293652e;
            if (!zHasNext) {
                arrayList.clear();
                kVar.f293696m.remove(arrayList);
                return;
            }
            j jVar = (j) it.next();
            h3 h3Var = jVar.f293685a;
            kVar.getClass();
            View view = h3Var.itemView;
            int i16 = jVar.f293688d - jVar.f293686b;
            int i17 = jVar.f293689e - jVar.f293687c;
            if (i16 != 0) {
                view.animate().translationX(0.0f);
            }
            if (i17 != 0) {
                view.animate().translationY(0.0f);
            }
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            kVar.f293699p.add(h3Var);
            viewPropertyAnimatorAnimate.setDuration(kVar.f7811e).setListener(new f(kVar, h3Var, i16, view, i17, viewPropertyAnimatorAnimate)).start();
        }
    }
}
