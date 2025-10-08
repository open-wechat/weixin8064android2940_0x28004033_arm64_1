package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;

/* loaded from: classes.dex */
public final class nk implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ok f98416d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98417e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f98418f;

    public nk(ok okVar, c75.s0 s0Var, int i16) {
        this.f98416d = okVar;
        this.f98417e = s0Var;
        this.f98418f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View itemView = this.f98417e.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        this.f98416d.getClass();
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar.Wc(itemView);
        aVar.pe(itemView, "recommend_pos_tag");
        aVar.ae(itemView, 40, 25496);
        aVar.Xd(itemView, ph5.b1.d(new oh5.l("view_position", Integer.valueOf(this.f98418f))));
        dz0.pa paVar = (dz0.pa) bv4.n0.c(dz0.pa.class);
        Context context = itemView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        pp2.k9 k9VarWc = ((dz0.d2) paVar).Wc(context);
        aVar.da(itemView, new mk(k9VarWc != null ? ((jz) k9VarWc).J3() : null));
    }
}
