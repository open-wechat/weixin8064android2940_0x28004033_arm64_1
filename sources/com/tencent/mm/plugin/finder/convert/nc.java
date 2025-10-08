package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;

/* loaded from: classes.dex */
public final class nc implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f98402d;

    public nc(View view) {
        this.f98402d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        View view = this.f98402d;
        aVar.pe(view, "from_finderuin_sns");
        aVar.ae(view, 32, 25496);
        dz0.pa paVar = (dz0.pa) bv4.n0.c(dz0.pa.class);
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        pp2.k9 k9VarWc = ((dz0.d2) paVar).Wc(context);
        aVar.da(view, new mc(k9VarWc != null ? ((jz) k9VarWc).J3() : null));
    }
}
