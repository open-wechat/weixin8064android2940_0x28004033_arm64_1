package com.tencent.mm.plugin.aa.ui;

import android.view.View;

/* loaded from: classes7.dex */
public class v4 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f68633d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v4(LaunchAAUI launchAAUI, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        super(false);
        this.f68633d = i1Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        this.f68633d.t();
    }
}
