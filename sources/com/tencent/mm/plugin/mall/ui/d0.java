package com.tencent.mm.plugin.mall.ui;

import android.content.DialogInterface;
import wq4.nw2;

/* loaded from: classes10.dex */
public class d0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nw2 f139574d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f139575e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f0 f139576f;

    public d0(f0 f0Var, nw2 nw2Var, int i16) {
        this.f139576f = f0Var;
        this.f139574d = nw2Var;
        this.f139575e = i16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexBaseUIv2", "onFunctionItemClick: onClick", null);
        StringBuilder sb6 = new StringBuilder();
        nw2 nw2Var = this.f139574d;
        sb6.append(nw2Var.f406084d.f404401d);
        sb6.append("");
        sf4.c.b(sb6.toString());
        MallIndexBaseUIv2.M6(this.f139576f.f139602a, nw2Var, this.f139575e);
    }
}
