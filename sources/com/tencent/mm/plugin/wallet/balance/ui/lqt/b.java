package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.plugin.wallet.balance.ui.lqt.WalletLqtSaveFetchUI;
import wq4.f34;

/* loaded from: classes10.dex */
public class b implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final f34 f168078d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f168079e;

    /* renamed from: f, reason: collision with root package name */
    public final c f168080f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d f168081g;

    public b(d dVar, Context context, f34 f34Var, c cVar) {
        this.f168081g = dVar;
        this.f168079e = context;
        this.f168078d = f34Var;
        this.f168080f = cVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        Context context;
        this.f168081g.f168110b = null;
        f34 f34Var = this.f168078d;
        if (f34Var == null || (context = this.f168079e) == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LqtDialogHelper", "LqtDialogBtn or context is null", null);
            return;
        }
        int i17 = f34Var.f398736e;
        if (i17 == 2) {
            com.tencent.mm.wallet_core.ui.r1.Y(context, f34Var.f398737f, true);
        } else if (i17 == 3) {
            com.tencent.mm.wallet_core.ui.r1.d0(f34Var.f398738g, f34Var.f398739h, 0, 1061);
        } else if (i17 == 4) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtDialogHelper", "continue action", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtDialogHelper", "jump type not support native or none", null);
        }
        c cVar = this.f168080f;
        if (cVar != null) {
            int i18 = f34Var.f398736e;
            WalletLqtSaveFetchUI.AnonymousClass42 anonymousClass42 = ((g7) cVar).f168169a;
            if (i18 == 2 || i18 == 3) {
                WalletLqtSaveFetchUI.this.f168039p1 = true;
            } else if (i18 == 4) {
                WalletLqtSaveFetchUI.this.f168029f.a();
            }
        }
    }
}
