package com.tencent.mm.ui.chatting.presenter;

import android.view.View;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.tools.m5;

/* loaded from: classes7.dex */
public class p0 implements com.tencent.mm.ui.chatting.adapter.i0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s0 f189971a;

    public p0(s0 s0Var) {
        this.f189971a = s0Var;
    }

    @Override // com.tencent.mm.ui.chatting.adapter.i0
    public void a(View view, int i16, com.tencent.mm.ui.chatting.adapter.f0 f0Var) {
        i8 i8VarCh = sn0.g0.ch(this.f189971a.f189996e, ((q0) f0Var).f186767d);
        if (i8VarCh == null) {
            int i17 = uk.b.f373543a;
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.GiftHistoryListPresenter", "msg info is null", null);
        } else {
            ((ux.o0) ((ox.r1) bv4.n0.c(ox.r1.class))).Ta(view.getContext(), i8VarCh, null);
        }
    }

    @Override // com.tencent.mm.ui.chatting.adapter.i0
    public void b(View view, int i16, com.tencent.mm.ui.chatting.adapter.f0 f0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GiftHistoryListPresenter", "[onItemLongClick] position:%s", Integer.valueOf(i16));
        bz4.a.f18829a.h(14, 7);
        new m5(view.getContext()).a(view, new n0(this), new o0(this, f0Var), null);
    }
}
