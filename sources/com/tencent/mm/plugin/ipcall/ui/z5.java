package com.tencent.mm.plugin.ipcall.ui;

import android.content.DialogInterface;
import nt0.n8;

/* loaded from: classes13.dex */
public class z5 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l6 f134621d;

    public z5(l6 l6Var) {
        this.f134621d = l6Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TalkUIController", "user choose end this call because isNotFree", null);
        l6 l6Var = this.f134621d;
        l6Var.f134451y.l(0, 0);
        ((com.tencent.mm.booter.notification.x) n8.f()).f(42);
        l6Var.f134449w.finish();
    }
}
