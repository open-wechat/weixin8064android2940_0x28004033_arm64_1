package to2;

import android.view.View;
import com.tencent.mm.plugin.finder.extension.reddot.j9;
import com.tencent.mm.plugin.finder.extension.reddot.k9;

/* loaded from: classes2.dex */
public final class j1 extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o1 f366267a;

    public j1(o1 o1Var) {
        this.f366267a = o1Var;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        o1 o1Var = this.f366267a;
        o1Var.A3().f366352f = z16;
        k9 k9Var = k9.f99846a;
        j9 j9Var = (j9) k9.Q.getValue();
        if (z16) {
            boolean z17 = false;
            if (j9Var != null && j9Var.f99557a) {
                z17 = true;
            }
            if (z17) {
                o1Var.K3(j9Var);
                return;
            }
        }
        o1Var.D3();
    }
}
