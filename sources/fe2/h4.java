package fe2;

import android.view.View;
import com.tencent.mm.plugin.finder.live.plugin.pb0;
import com.tencent.mm.plugin.finder.live.plugin.sg;

/* loaded from: classes3.dex */
public final class h4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228106d;

    public h4(l5 l5Var) {
        this.f228106d = l5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        pb0 pb0Var;
        l5 l5Var = this.f228106d;
        sg sgVar = l5Var.f228190p;
        if (sgVar == null || (view = sgVar.f108272w) == null || (pb0Var = l5Var.U) == null) {
            return;
        }
        pb0Var.f107821x = view;
        pb0Var.w1(view);
    }
}
