package com.tencent.mm.plugin.aa.ui;

import android.view.View;
import android.widget.TextView;

/* loaded from: classes10.dex */
public class j7 implements com.tencent.mm.wallet_core.ui.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ wq4.d0 f68501a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TextView f68502b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ PaylistAAUI f68503c;

    public j7(PaylistAAUI paylistAAUI, wq4.d0 d0Var, TextView textView) {
        this.f68503c = paylistAAUI;
        this.f68501a = d0Var;
        this.f68502b = textView;
    }

    @Override // com.tencent.mm.wallet_core.ui.z
    public void onClick(View view) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.PaylistAAUI", "launcherTipTv img click", null);
        com.tencent.mm.sdk.platformtools.x3.h(new i7(this));
    }
}
