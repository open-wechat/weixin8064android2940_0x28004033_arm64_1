package i44;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.h3;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class r implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f266835d;

    /* renamed from: e */
    public final /* synthetic */ b0 f266836e;

    public r(b0 b0Var, ArrayList arrayList) {
        this.f266836e = b0Var;
        this.f266835d = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList = this.f266835d;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            b0 b0Var = this.f266836e;
            if (!zHasNext) {
                arrayList.clear();
                b0Var.f266753m.remove(arrayList);
                return;
            }
            a0 a0Var = (a0) it.next();
            h3 h3Var = a0Var.f266740a;
            b0Var.getClass();
            View view = h3Var.itemView;
            int i16 = a0Var.f266743d - a0Var.f266741b;
            int i17 = a0Var.f266744e - a0Var.f266742c;
            if (i16 != 0) {
                view.animate().translationX(0.0f);
            }
            if (i17 != 0) {
                view.animate().translationY(0.0f);
            }
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            b0Var.f266756p.add(h3Var);
            viewPropertyAnimatorAnimate.setDuration(b0Var.f7811e).setListener(new w(b0Var, h3Var, i16, view, i17, viewPropertyAnimatorAnimate)).start();
        }
    }
}
