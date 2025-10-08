package ep1;

import android.view.ViewGroup;

/* loaded from: classes10.dex */
public class t2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b3 f222859d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a3 f222860e;

    public t2(b3 b3Var, a3 a3Var) {
        this.f222859d = b3Var;
        this.f222860e = a3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        b3 b3Var = this.f222859d;
        ViewGroup.LayoutParams layoutParams = b3Var.V.getLayoutParams();
        if (b3Var.f222697k.getHeight() != 0) {
            layoutParams.height = b3Var.f222697k.getHeight();
        } else {
            layoutParams.height = (int) this.f222860e.f222673y;
        }
        b3Var.V.setLayoutParams(layoutParams);
    }
}
