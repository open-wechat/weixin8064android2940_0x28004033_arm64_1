package com.tencent.mm.plugin.collect.reward.ui;

import android.view.View;
import com.tencent.mm.plugin.wallet_core.ui.c7;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public class z implements c7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ QrRewardMainUI f90922a;

    public z(QrRewardMainUI qrRewardMainUI) {
        this.f90922a = qrRewardMainUI;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.c7
    public void a(View view) {
        m2.j("MicroMsg.QrRewardMainUI", "click save code", null);
        n70.b0 b0Var = (n70.b0) bv4.n0.c(n70.b0.class);
        ((m70.g) b0Var).ma(this.f90922a, new x(this), new y(this));
    }
}
