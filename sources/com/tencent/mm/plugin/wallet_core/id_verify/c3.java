package com.tencent.mm.plugin.wallet_core.id_verify;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class c3 implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f169329a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WcPayRealnameVerifyIdInputUI f169330b;

    public c3(WcPayRealnameVerifyIdInputUI wcPayRealnameVerifyIdInputUI, com.tencent.mm.ui.widget.dialog.o3 o3Var) {
        this.f169330b = wcPayRealnameVerifyIdInputUI;
        this.f169329a = o3Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public void a() {
        this.f169329a.z();
        com.tencent.mm.wallet_core.ui.r1.t0(21, 1, x8.i1(), this.f169330b.V);
    }
}
