package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;
import com.tencent.mm.R;
import com.tencent.wxmm.v2helper;

/* loaded from: classes13.dex */
public class ag implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f69416d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RegSetInfoUI f69417e;

    public ag(RegSetInfoUI regSetInfoUI, com.tencent.mm.modelbase.n1 n1Var) {
        this.f69417e = regSetInfoUI;
        this.f69416d = n1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        RegSetInfoUI regSetInfoUI = this.f69417e;
        String strTrim = regSetInfoUI.f69321e.getText().toString().trim();
        String strTrim2 = regSetInfoUI.f69322f.getText().toString().trim();
        if (strTrim == null || strTrim.length() <= 0) {
            tw4.e1.i(regSetInfoUI, R.string.f49169k60, R.string.hwx);
            return;
        }
        regSetInfoUI.hideVKB();
        int iM6 = regSetInfoUI.M6();
        String strL6 = regSetInfoUI.L6();
        rg0.j1.d().a(v2helper.EMethodSetIosMicAbCheckOff, regSetInfoUI);
        rz0.l1 l1Var = new rz0.l1(strL6, regSetInfoUI.f69329p, iM6, strTrim, strTrim2, ((rz0.k1) ((rz0.l1) this.f69416d).f350958d).f350950b.f351055a.f395525f, regSetInfoUI.f69334u.getSecImgCode());
        rg0.j1.d().g(l1Var);
        regSetInfoUI.f69324h = tw4.e1.P(regSetInfoUI, regSetInfoUI.getString(R.string.f46545yv), regSetInfoUI.getString(R.string.hxk), true, true, new zf(this, l1Var));
    }
}
