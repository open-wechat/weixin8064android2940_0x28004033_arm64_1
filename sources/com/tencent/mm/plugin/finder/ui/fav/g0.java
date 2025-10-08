package com.tencent.mm.plugin.finder.ui.fav;

import android.content.Context;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public final class g0 extends po2.y {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f121492a;

    public g0(WeakReference rTabUIc) {
        kotlin.jvm.internal.o.g(rTabUIc, "rTabUIc");
        this.f121492a = rTabUIc;
    }

    @Override // po2.y, po2.z
    public void b(Context context, po2.i tab) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(tab, "tab");
        super.b(context, tab);
        j0 j0Var = (j0) this.f121492a.get();
        if (j0Var != null) {
            di5.l lVar = j0Var.f121502x;
            if (lVar != null) {
                lVar.invoke(Integer.valueOf(tab.f329203a));
            }
            j0Var.f121501w = tab.f329203a;
        }
    }
}
