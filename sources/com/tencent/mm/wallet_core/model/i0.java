package com.tencent.mm.wallet_core.model;

import android.app.Activity;
import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class i0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Activity f200555d;

    /* renamed from: e */
    public final /* synthetic */ p0 f200556e;

    public i0(p0 p0Var, Activity activity) {
        this.f200556e = p0Var;
        this.f200555d = activity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.JumpRemind", "onClick1 ", null);
        p0 p0Var = this.f200556e;
        o0 o0Var = p0Var.f200610f;
        if (o0Var == null || !o0Var.f200600c.equals("right_button_wording")) {
            p0Var.f200612h.onCancel();
        } else {
            p0Var.e(this.f200555d);
        }
    }
}
