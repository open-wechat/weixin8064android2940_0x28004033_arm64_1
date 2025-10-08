package com.tencent.mm.plugin.setting.ui.setting;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public class n3 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f151839d;

    /* renamed from: e */
    public final /* synthetic */ SelfQRCodeUI f151840e;

    public n3(SelfQRCodeUI selfQRCodeUI, com.tencent.mm.modelbase.n1 n1Var) {
        this.f151840e = selfQRCodeUI;
        this.f151839d = n1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f151839d);
        SelfQRCodeUI selfQRCodeUI = this.f151840e;
        if (!com.tencent.mm.storage.d3.E4(selfQRCodeUI.f150808m)) {
            yt.u2 u2Var = (yt.u2) bv4.n0.c(yt.u2.class);
            String str = selfQRCodeUI.f150808m;
            ((xt.o) u2Var).getClass();
            if (!bu0.z.i(str)) {
                return;
            }
        }
        selfQRCodeUI.finish();
    }
}
