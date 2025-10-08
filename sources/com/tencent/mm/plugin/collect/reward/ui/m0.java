package com.tencent.mm.plugin.collect.reward.ui;

import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class m0 implements fp1.b {

    /* renamed from: a */
    public final /* synthetic */ fp1.i f90901a;

    /* renamed from: b */
    public final /* synthetic */ QrRewardSetMoneyUI f90902b;

    public m0(QrRewardSetMoneyUI qrRewardSetMoneyUI, fp1.i iVar) {
        this.f90902b = qrRewardSetMoneyUI;
        this.f90901a = iVar;
    }

    @Override // fp1.b
    public void a(int i16, int i17, String str, n1 n1Var) {
        fp1.i iVar = this.f90901a;
        m2.e("MicroMsg.QrRewardSetMoneyUI", "set code error: %s, %s", Integer.valueOf(iVar.f232580n.f416384d), iVar.f232580n.f416385e);
        boolean zK0 = x8.K0(iVar.f232580n.f416385e);
        QrRewardSetMoneyUI qrRewardSetMoneyUI = this.f90902b;
        if (zK0) {
            co.a.makeText(qrRewardSetMoneyUI, R.string.hpc, 1).show();
        } else {
            co.a.makeText(qrRewardSetMoneyUI, iVar.f232580n.f416385e, 1).show();
        }
    }
}
