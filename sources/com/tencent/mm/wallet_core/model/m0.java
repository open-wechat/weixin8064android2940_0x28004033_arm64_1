package com.tencent.mm.wallet_core.model;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class m0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ q f200580d;

    /* renamed from: e */
    public final /* synthetic */ p0 f200581e;

    public m0(p0 p0Var, q qVar) {
        this.f200581e = p0Var;
        this.f200580d = qVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.JumpRemind", "onClick2", null);
        p0 p0Var = this.f200581e;
        o0 o0Var = p0Var.f200610f;
        q qVar = this.f200580d;
        if (o0Var == null || !o0Var.f200600c.equals("left_button_wording")) {
            qVar.onCancel();
        } else {
            o0 o0Var2 = p0Var.f200610f;
            qVar.a(o0Var2.f200598a, o0Var2.f200599b);
        }
    }
}
