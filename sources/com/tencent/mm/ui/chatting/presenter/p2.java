package com.tencent.mm.ui.chatting.presenter;

import android.content.Context;
import android.view.View;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.tools.m5;

/* loaded from: classes7.dex */
public class p2 implements com.tencent.mm.ui.chatting.adapter.i0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t2 f189973a;

    public p2(t2 t2Var) {
        this.f189973a = t2Var;
    }

    @Override // com.tencent.mm.ui.chatting.adapter.i0
    public void a(View view, int i16, com.tencent.mm.ui.chatting.adapter.f0 f0Var) {
        r2 r2Var = (r2) f0Var;
        i8 i8VarCh = sn0.g0.ch(this.f189973a.f189996e, r2Var.f186767d);
        if (i8VarCh == null) {
            return;
        }
        int iOrdinal = r2Var.f189991j.ordinal();
        kotlinx.coroutines.h2 h2Var = kotlinx.coroutines.h2.f293122d;
        String talker = r2Var.f186768e;
        if (iOrdinal == 0) {
            int i17 = uk.b.f373543a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShopAndProductListPresenter", "click SHOP item", null);
            ox.o1 o1Var = (ox.o1) bv4.n0.c(ox.o1.class);
            Context context = view.getContext();
            nx.l lVar = (nx.l) o1Var;
            lVar.getClass();
            kotlin.jvm.internal.o.g(context, "context");
            kotlin.jvm.internal.o.g(talker, "talker");
            kotlinx.coroutines.l.d(h2Var, null, null, new nx.i(lVar, context, talker, i8VarCh, null), 3, null);
            return;
        }
        if (iOrdinal != 1) {
            return;
        }
        int i18 = uk.b.f373543a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShopAndProductListPresenter", "click PRODUCT item", null);
        ox.o1 o1Var2 = (ox.o1) bv4.n0.c(ox.o1.class);
        Context context2 = view.getContext();
        nx.l lVar2 = (nx.l) o1Var2;
        lVar2.getClass();
        kotlin.jvm.internal.o.g(context2, "context");
        kotlin.jvm.internal.o.g(talker, "talker");
        kotlinx.coroutines.l.d(h2Var, null, null, new nx.h(lVar2, context2, talker, i8VarCh, null), 3, null);
    }

    @Override // com.tencent.mm.ui.chatting.adapter.i0
    public void b(View view, int i16, com.tencent.mm.ui.chatting.adapter.f0 f0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShopAndProductListPresenter", "[onItemLongClick] position:%s", Integer.valueOf(i16));
        bz4.a.f18829a.h(14, 3);
        new m5(view.getContext()).a(view, new n2(this), new o2(this, f0Var), null);
    }
}
