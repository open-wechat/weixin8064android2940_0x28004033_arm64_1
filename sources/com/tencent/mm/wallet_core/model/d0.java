package com.tencent.mm.wallet_core.model;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.s6;

/* loaded from: classes10.dex */
public class d0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f200522d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s6 f200523e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ double f200524f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ e0 f200525g;

    public d0(Context context, s6 s6Var, double d16, e0 e0Var) {
        this.f200522d = context;
        this.f200523e = s6Var;
        this.f200524f = d16;
        this.f200525g = e0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.JumpItemUtil", "showAmountRemindWin() left_button click!", null);
        f0.c(this.f200522d, this.f200523e.f409619e, Double.valueOf(this.f200524f), this.f200525g);
    }
}
