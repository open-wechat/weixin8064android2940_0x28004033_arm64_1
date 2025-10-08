package com.tencent.mm.plugin.aa.ui;

import android.view.View;

/* loaded from: classes7.dex */
public class e3 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f68431d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LaunchAAUI f68432e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e3(LaunchAAUI launchAAUI, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        super(false);
        this.f68432e = launchAAUI;
        this.f68431d = i1Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        int i16 = LaunchAAUI.K1;
        com.tencent.mm.sdk.platformtools.r4 r4VarH = com.tencent.mm.sdk.platformtools.r4.H("aa_pay");
        r4VarH.getClass();
        r4VarH.putBoolean("new_user_guide_show", false);
        this.f68431d.t();
        this.f68432e.W6(2);
    }
}
