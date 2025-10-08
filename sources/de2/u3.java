package de2;

import android.view.View;
import com.tencent.mm.plugin.finder.live.plugin.pb0;
import com.tencent.mm.plugin.finder.live.plugin.sg;

/* loaded from: classes3.dex */
public final class u3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k4 f210539d;

    public u3(k4 k4Var) {
        this.f210539d = k4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        pb0 pb0Var;
        k4 k4Var = this.f210539d;
        sg sgVar = k4Var.f210440k;
        if (sgVar == null || (view = sgVar.f108272w) == null || (pb0Var = k4Var.f210457w) == null) {
            return;
        }
        pb0Var.f107821x = view;
        pb0Var.w1(view);
    }
}
