package com.tencent.mm.plugin.collect.reward.ui;

import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import tw4.e1;
import wq4.pu;

/* loaded from: classes10.dex */
public class i implements fp1.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ fp1.g f90888a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ QrRewardGrantUI f90889b;

    public i(QrRewardGrantUI qrRewardGrantUI, fp1.g gVar) {
        this.f90889b = qrRewardGrantUI;
        this.f90888a = gVar;
    }

    @Override // fp1.b
    public void a(int i16, int i17, String str, n1 n1Var) {
        fp1.g gVar = this.f90888a;
        pu puVar = gVar.f232574n;
        String str2 = puVar.f407639f;
        QrRewardGrantUI qrRewardGrantUI = this.f90889b;
        qrRewardGrantUI.f90806u = str2;
        qrRewardGrantUI.f90807v = puVar.f407640g;
        qrRewardGrantUI.f90808w = puVar.f407641h;
        qrRewardGrantUI.f90809x = puVar.f407644n;
        qrRewardGrantUI.f90810y = puVar.f407645o;
        m2.j("MicroMsg.QrRewardGrantUI", "remind str: %s", puVar.f407643m);
        if (x8.K0(gVar.f232574n.f407643m)) {
            QrRewardGrantUI.M6(qrRewardGrantUI);
        } else {
            e1.z(qrRewardGrantUI.getContext(), gVar.f232574n.f407643m, "", qrRewardGrantUI.getString(R.string.hz5), qrRewardGrantUI.getString(R.string.f46319sg), new g(this), new h(this));
        }
    }
}
