package com.tencent.mm.plugin.recharge.ui;

import android.content.DialogInterface;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class z implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f146037d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ PhoneRechargeUI f146038e;

    public z(PhoneRechargeUI phoneRechargeUI, String str) {
        this.f146038e = phoneRechargeUI;
        this.f146037d = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        String str = this.f146037d;
        PhoneRechargeUI phoneRechargeUI = this.f146038e;
        PhoneRechargeUI.O6(phoneRechargeUI, PhoneRechargeUI.N6(phoneRechargeUI, str), phoneRechargeUI.getString(R.string.f49345ky3), "");
    }
}
