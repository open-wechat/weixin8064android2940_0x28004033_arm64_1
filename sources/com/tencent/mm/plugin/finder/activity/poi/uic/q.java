package com.tencent.mm.plugin.finder.activity.poi.uic;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;

/* loaded from: classes2.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f96273d;

    public q(u0 u0Var) {
        this.f96273d = u0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Activity context = this.f96273d.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        m1 m1Var = (m1) zVar.a((AppCompatActivity) context).a(m1.class);
        if (m1Var.M3().isEmpty()) {
            return;
        }
        FinderHomeTabFragment fragment = m1Var.getActiveFragment();
        kotlin.jvm.internal.o.g(fragment, "fragment");
        f1 f1Var = (f1) d05.z.f207384a.b(fragment).e(f1.class);
        if (f1Var == null || f1Var.D3().getDataList().isEmpty()) {
            return;
        }
        f1Var.G3().f101166n.getRecyclerView().e1();
        f1Var.G3().f101166n.setTranslationY(0.0f);
    }
}
