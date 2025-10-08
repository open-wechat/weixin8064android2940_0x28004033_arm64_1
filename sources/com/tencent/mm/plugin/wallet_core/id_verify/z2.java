package com.tencent.mm.plugin.wallet_core.id_verify;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class z2 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pf4.g f169519d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WcPayRealnameVerifyIdInputUI f169520e;

    public z2(WcPayRealnameVerifyIdInputUI wcPayRealnameVerifyIdInputUI, pf4.g gVar) {
        this.f169520e = wcPayRealnameVerifyIdInputUI;
        this.f169519d = gVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WcPayRealnameVerifyIdInputUI", "NetSceneRealNameVerify dialog lOk", null);
        int i17 = WcPayRealnameVerifyIdInputUI.Y;
        this.f169520e.M6(this.f169519d);
        rf4.y0.a(1);
    }
}
