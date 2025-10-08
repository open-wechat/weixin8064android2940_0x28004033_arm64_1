package com.tencent.mm.plugin.collect.reward.ui;

import android.os.Bundle;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.k75;
import wq4.tt;

/* loaded from: classes10.dex */
public class c0 implements fp1.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ fp1.d f90874a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ QrRewardMainUI f90875b;

    public c0(QrRewardMainUI qrRewardMainUI, fp1.d dVar) {
        this.f90875b = qrRewardMainUI;
        this.f90874a = dVar;
    }

    @Override // fp1.b
    public void a(int i16, int i17, String str, n1 n1Var) throws ClassNotFoundException {
        fp1.d dVar = this.f90874a;
        m2.e("MicroMsg.QrRewardMainUI", "get code error: %s, %s", Integer.valueOf(dVar.f232566n.f411017d), dVar.f232566n.f411018e);
        tt ttVar = dVar.f232566n;
        int i18 = ttVar.f411017d;
        QrRewardMainUI qrRewardMainUI = this.f90875b;
        if (i18 != 416) {
            if (!x8.K0(ttVar.f411018e)) {
                co.a.makeText(qrRewardMainUI, dVar.f232566n.f411018e, 0).show();
            }
            if (dVar.f232568p) {
                return;
            }
            QrRewardMainUI.L6(qrRewardMainUI, false);
            return;
        }
        k75 k75Var = ttVar.f411031u;
        qrRewardMainUI.f90815f.setVisibility(4);
        Bundle bundle = new Bundle();
        bundle.putString("realname_verify_process_jump_activity", ".reward.ui.CollectMainUI");
        bundle.putString("realname_verify_process_jump_plugin", "collect");
        QrRewardMainUI qrRewardMainUI2 = this.f90875b;
        tt ttVar2 = dVar.f232566n;
        qf4.q.d(qrRewardMainUI2, ttVar2.f411017d, ttVar2.f411031u, bundle, true, new b0(this), null, 1011, 2);
    }
}
