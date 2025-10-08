package com.tencent.mm.ui.chatting;

import android.app.Activity;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class x8 implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i40.d0 f193296a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Activity f193297b;

    public x8(c9 c9Var, i40.d0 d0Var, Activity activity) {
        this.f193296a = d0Var;
        this.f193297b = activity;
    }

    @Override // i40.f0
    public void fail() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EggMgr", "openLiteApp fail %s.", this.f193296a.f266620a);
        int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        Activity activity = this.f193297b;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(activity);
        b4Var.f198353c = activity.getResources().getString(R.string.ggb);
        b4Var.c();
    }

    @Override // i40.f0
    public void success() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EggMgr", "openLiteApp success %s.", this.f193296a.f266620a);
    }
}
