package com.tencent.mm.plugin.mall.ui;

import android.content.DialogInterface;
import wq4.nw2;

/* loaded from: classes10.dex */
public class e0 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nw2 f139589d;

    public e0(f0 f0Var, nw2 nw2Var) {
        this.f139589d = nw2Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexBaseUIv2", "onFunctionItemClick: onCancel", null);
        sf4.c.b(this.f139589d.f406084d.f404401d + "");
    }
}
