package com.tencent.mm.plugin.setting.ui.setting;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public class o3 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelfQRCodeUI f151865d;

    public o3(SelfQRCodeUI selfQRCodeUI) {
        this.f151865d = selfQRCodeUI;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        SelfQRCodeUI selfQRCodeUI = this.f151865d;
        boolean zE4 = com.tencent.mm.storage.d3.E4(selfQRCodeUI.f150808m);
        yt.u2 u2Var = (yt.u2) bv4.n0.c(yt.u2.class);
        String str = selfQRCodeUI.f150808m;
        ((xt.o) u2Var).getClass();
        boolean zI = bu0.z.i(str);
        if (!zI && !zE4) {
            g4Var.a(2, R.string.f48758ih2);
        }
        g4Var.a(1, R.string.f48761ih5);
        if (!zI) {
            g4Var.a(3, R.string.ihk);
        }
        if (selfQRCodeUI.f150809n) {
            g4Var.a(4, R.string.ihj);
        }
    }
}
