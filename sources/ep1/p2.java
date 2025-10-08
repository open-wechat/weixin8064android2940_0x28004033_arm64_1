package ep1;

import android.view.ViewGroup;

/* loaded from: classes10.dex */
public class p2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ q2 f222827d;

    public p2(q2 q2Var) {
        this.f222827d = q2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        q2 q2Var = this.f222827d;
        ViewGroup.LayoutParams layoutParams = q2Var.f222829d.O.getLayoutParams();
        layoutParams.height = q2Var.f222829d.f222695i.getHeight();
        q2Var.f222829d.O.setLayoutParams(layoutParams);
    }
}
