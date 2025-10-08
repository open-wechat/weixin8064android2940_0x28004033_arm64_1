package com.tencent.mm.wallet_core.model;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.s6;

/* loaded from: classes10.dex */
public class c0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f200512d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s6 f200513e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ double f200514f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ e0 f200515g;

    public c0(Context context, s6 s6Var, double d16, e0 e0Var) {
        this.f200512d = context;
        this.f200513e = s6Var;
        this.f200514f = d16;
        this.f200515g = e0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.JumpItemUtil", "showAmountRemindWin() right_button click!", null);
        f0.c(this.f200512d, this.f200513e.f409620f, Double.valueOf(this.f200514f), this.f200515g);
    }
}
