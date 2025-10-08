package com.tencent.mm.plugin.wallet.balance.model.lqt;

import android.content.Context;
import android.content.DialogInterface;
import wq4.hy4;

/* loaded from: classes10.dex */
public class c3 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ hy4 f167598d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f167599e;

    public c3(hy4 hy4Var, Context context) {
        this.f167598d = hy4Var;
        this.f167599e = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        hy4 hy4Var = this.f167598d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtUtil", "click item, type: %s", Integer.valueOf(hy4Var.f401147e));
        int i17 = hy4Var.f401147e;
        if (i17 == 1) {
            return;
        }
        if (i17 == 2) {
            com.tencent.mm.wallet_core.ui.r1.Y(this.f167599e, hy4Var.f401148f, true);
        } else if (i17 == 3) {
            com.tencent.mm.wallet_core.ui.r1.d0(hy4Var.f401149g, hy4Var.f401150h, 0, 1061);
        }
    }
}
