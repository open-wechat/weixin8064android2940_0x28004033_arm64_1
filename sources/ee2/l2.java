package ee2;

import android.view.View;
import com.tencent.mm.plugin.finder.live.plugin.pb0;
import com.tencent.mm.plugin.finder.live.plugin.sg;

/* loaded from: classes3.dex */
public final class l2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r2 f220652d;

    public l2(r2 r2Var) {
        this.f220652d = r2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        pb0 pb0Var;
        r2 r2Var = this.f220652d;
        sg sgVar = r2Var.f220700l;
        if (sgVar == null || (view = sgVar.f108272w) == null || (pb0Var = r2Var.f220717x) == null) {
            return;
        }
        pb0Var.f107821x = view;
        pb0Var.w1(view);
    }
}
