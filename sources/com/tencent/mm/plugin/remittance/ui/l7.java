package com.tencent.mm.plugin.remittance.ui;

import android.content.DialogInterface;
import android.view.KeyEvent;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes3.dex */
public final class l7 implements DialogInterface.OnKeyListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f148501d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RemittanceRemarkInputHalfPage f148502e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MMEditText f148503f;

    public l7(com.tencent.mm.ui.widget.dialog.o3 o3Var, RemittanceRemarkInputHalfPage remittanceRemarkInputHalfPage, MMEditText mMEditText) {
        this.f148501d = o3Var;
        this.f148502e = remittanceRemarkInputHalfPage;
        this.f148503f = mMEditText;
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return false;
        }
        com.tencent.mm.ui.widget.dialog.o3 o3Var = this.f148501d;
        if (!o3Var.h()) {
            return false;
        }
        RemittanceRemarkInputHalfPage remittanceRemarkInputHalfPage = this.f148502e;
        if (remittanceRemarkInputHalfPage.f148253m > 0) {
            remittanceRemarkInputHalfPage.f148247d.hideVKB(this.f148503f);
            return false;
        }
        o3Var.z();
        return false;
    }
}
