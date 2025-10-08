package com.tencent.mm.plugin.remittance.ui;

import android.app.Dialog;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class n4 implements e65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Dialog f148528a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RemittanceDetailUI f148529b;

    public n4(RemittanceDetailUI remittanceDetailUI, Dialog dialog) {
        this.f148529b = remittanceDetailUI;
        this.f148528a = dialog;
    }

    @Override // e65.e
    public void a(Object obj) {
        Dialog dialog = this.f148528a;
        if (dialog != null) {
            dialog.dismiss();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailUI", "fetch detail failed: %s", obj);
        if (obj != null) {
            boolean z16 = obj instanceof String;
            RemittanceDetailUI remittanceDetailUI = this.f148529b;
            co.a.makeText(remittanceDetailUI, z16 ? obj.toString() : remittanceDetailUI.getString(R.string.kpu), 1).show();
        }
    }
}
