package com.tencent.mm.ui.chatting.component;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes7.dex */
public final class w0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f188281d;

    public w0(a1 a1Var) {
        this.f188281d = a1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a1 a1Var = this.f188281d;
        Object objO = a1Var.f186947d.o();
        a1Var.y0(objO instanceof RecyclerView ? (RecyclerView) objO : null);
        if (a1Var.i0()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatItemQuickSelectComponent", "show DownQuickSelectView when first select", null);
            a1Var.u0();
        }
    }
}
