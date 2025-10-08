package m42;

import com.tencent.mm.app.l2;
import java.lang.ref.WeakReference;
import pp2.x6;

/* loaded from: classes9.dex */
public final class r implements l2 {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f302384d;

    public r(WeakReference rFreqController) {
        kotlin.jvm.internal.o.g(rFreqController, "rFreqController");
        this.f302384d = rFreqController;
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        x6 x6Var = (x6) this.f302384d.get();
        if (x6Var != null) {
            g1 g1Var = (g1) x6Var;
            g1Var.k().post(new c1(g1Var));
        }
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
        x6 x6Var = (x6) this.f302384d.get();
        if (x6Var != null) {
            g1 g1Var = (g1) x6Var;
            g1Var.k().post(new e1(g1Var));
        }
    }
}
