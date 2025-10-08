package com.tencent.mm.ui.chatting.presenter;

import android.view.View;
import com.tencent.mm.sdk.platformtools.i9;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.d6;
import com.tencent.mm.ui.tools.m5;

/* loaded from: classes7.dex */
public class z1 implements com.tencent.mm.ui.chatting.adapter.i0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c2 f190054a;

    public z1(c2 c2Var) {
        this.f190054a = c2Var;
    }

    @Override // com.tencent.mm.ui.chatting.adapter.i0
    public void a(View view, int i16, com.tencent.mm.ui.chatting.adapter.f0 f0Var) {
        if (i9.SessionMusic.k(view.getContext(), null)) {
            c2 c2Var = this.f190054a;
            i8 i8VarCh = sn0.g0.ch(c2Var.f189996e, f0Var.f186767d);
            d6.f188462a.c(c2Var.f189995d, i8VarCh, rn0.q.u(i8VarCh.j()));
        }
    }

    @Override // com.tencent.mm.ui.chatting.adapter.i0
    public void b(View view, int i16, com.tencent.mm.ui.chatting.adapter.f0 f0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicHistoryListPresenter", "[onItemLongClick] position:%s", Integer.valueOf(i16));
        bz4.a.f18829a.h(14, 3);
        new m5(view.getContext()).a(view, new x1(this), new y1(this, f0Var), null);
    }
}
