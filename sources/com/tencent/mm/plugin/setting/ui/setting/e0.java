package com.tencent.mm.plugin.setting.ui.setting;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public final class e0 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f151513d;

    /* renamed from: e */
    public final /* synthetic */ ColorfulChatroomQRCodeUI f151514e;

    public e0(com.tencent.mm.modelbase.n1 n1Var, ColorfulChatroomQRCodeUI colorfulChatroomQRCodeUI) {
        this.f151513d = n1Var;
        this.f151514e = colorfulChatroomQRCodeUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f151513d);
        int i16 = ColorfulChatroomQRCodeUI.f150736u;
        ColorfulChatroomQRCodeUI colorfulChatroomQRCodeUI = this.f151514e;
        if (!com.tencent.mm.storage.d3.E4(colorfulChatroomQRCodeUI.getUserName())) {
            yt.u2 u2Var = (yt.u2) bv4.n0.c(yt.u2.class);
            String userName = colorfulChatroomQRCodeUI.getUserName();
            ((xt.o) u2Var).getClass();
            if (!bu0.z.i(userName)) {
                return;
            }
        }
        colorfulChatroomQRCodeUI.finish();
    }
}
