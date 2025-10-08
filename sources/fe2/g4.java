package fe2;

import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.plugin.pb0;
import com.tencent.mm.plugin.finder.live.plugin.za0;

/* loaded from: classes3.dex */
public final class g4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228095d;

    public g4(l5 l5Var) {
        this.f228095d = l5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        pb0 pb0Var;
        l5 l5Var = this.f228095d;
        za0 za0Var = l5Var.f228187o;
        if (za0Var == null || (viewGroup = za0Var.f3734d) == null || (pb0Var = l5Var.U) == null) {
            return;
        }
        pb0Var.f107821x = viewGroup;
        pb0Var.w1(viewGroup);
    }
}
