package com.tencent.mm.wallet_core.model;

import android.app.Activity;
import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class j0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Activity f200564d;

    /* renamed from: e */
    public final /* synthetic */ p0 f200565e;

    public j0(p0 p0Var, Activity activity) {
        this.f200565e = p0Var;
        this.f200564d = activity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.JumpRemind", "onClick2", null);
        p0 p0Var = this.f200565e;
        o0 o0Var = p0Var.f200610f;
        if (o0Var == null || !o0Var.f200600c.equals("left_button_wording")) {
            p0Var.f200612h.onCancel();
        } else {
            p0Var.e(this.f200564d);
        }
    }
}
