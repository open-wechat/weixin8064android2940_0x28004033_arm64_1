package com.tencent.mm.plugin.collect.reward.ui;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.tt;

/* loaded from: classes10.dex */
public class d0 implements fp1.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ fp1.d f90877a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ QrRewardMainUI f90878b;

    public d0(QrRewardMainUI qrRewardMainUI, fp1.d dVar) {
        this.f90878b = qrRewardMainUI;
        this.f90877a = dVar;
    }

    @Override // fp1.b
    public void a(int i16, int i17, String str, n1 n1Var) throws Throwable {
        fp1.d dVar = this.f90877a;
        tt ttVar = dVar.f232566n;
        String str2 = ttVar.f411022i;
        QrRewardMainUI qrRewardMainUI = this.f90878b;
        qrRewardMainUI.B = str2;
        qrRewardMainUI.F = ttVar.f411030t;
        qrRewardMainUI.G = ttVar.f411023m;
        qrRewardMainUI.C = ttVar.f411024n;
        String str3 = ttVar.f411025o;
        qrRewardMainUI.getClass();
        tt ttVar2 = dVar.f232566n;
        qrRewardMainUI.f90831y = !ttVar2.f411019f;
        qrRewardMainUI.D = ttVar2.f411028r;
        qrRewardMainUI.E = ttVar2.f411027q;
        qrRewardMainUI.f90830x = ttVar2.f411032v;
        qrRewardMainUI.I = true;
        qrRewardMainUI.A = ttVar2.f411033w;
        qrRewardMainUI.S6();
        qrRewardMainUI.f90829w.setBannerData(qrRewardMainUI.f90830x);
        if (qrRewardMainUI.f90831y) {
            if (x8.K0(qrRewardMainUI.A)) {
                tt ttVar3 = dVar.f232566n;
                qrRewardMainUI.N6(ttVar3.f411020g, ttVar3.f411021h, false);
            } else {
                qrRewardMainUI.T6();
            }
            qrRewardMainUI.P6();
            qrRewardMainUI.Q6();
        } else {
            qrRewardMainUI.getClass();
            m2.j("MicroMsg.QrRewardMainUI", "show first guide view", null);
            qrRewardMainUI.f90818i.setVisibility(8);
            qrRewardMainUI.f90817h.setVisibility(0);
            qrRewardMainUI.f90816g.setOnClickListener(new s(qrRewardMainUI));
        }
        qrRewardMainUI.f90832z = dVar.f232566n.f411020g;
        qrRewardMainUI.getClass();
        String str4 = qrRewardMainUI.f90832z;
    }
}
