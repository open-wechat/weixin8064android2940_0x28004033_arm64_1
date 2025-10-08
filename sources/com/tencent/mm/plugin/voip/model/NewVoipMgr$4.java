package com.tencent.mm.plugin.voip.model;

import android.content.Intent;
import android.telephony.SignalStrength;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;

/* loaded from: classes13.dex */
class NewVoipMgr$4 implements ha0.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f166250a;

    public NewVoipMgr$4(d0 d0Var) {
        this.f166250a = d0Var;
    }

    @Override // ha0.f
    public void a(final int i16) {
        ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.voip.model.NewVoipMgr$4$$a
            @Override // java.lang.Runnable
            public final void run() {
                String string;
                String str;
                int i17 = i16;
                Integer numValueOf = Integer.valueOf(i17);
                final d0 d0Var = this.f166235d.f166250a;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.NewVoipMgr", "onCallStateChanged :%d, isStartVoip: %b,oldState:%d", numValueOf, Boolean.valueOf(d0Var.H), Integer.valueOf(d0Var.S));
                if (d0Var.H) {
                    int i18 = d0Var.S;
                    if ((i18 == 0 && i17 == 1) || (i18 == 0 && i17 == 2)) {
                        d0Var.P++;
                    }
                    nd4.z zVar = d0Var.f166321d;
                    if (i17 == 1) {
                        d0Var.f166320J = true;
                        if (i18 == 0) {
                            d0Var.M = System.currentTimeMillis();
                        }
                        d0Var.S = 1;
                        yc4.v.fa().A(1, 1);
                        d0Var.U = true;
                    } else if (i17 == 2) {
                        d0Var.f166320J = false;
                        if (i18 == 1) {
                            d0Var.N = System.currentTimeMillis();
                        }
                        d0Var.S = 2;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.NewVoipMgr", "phone call coming now!", null);
                        if (nd4.n0.h(d0Var.f166322e.f310485a)) {
                            string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.kab, d0Var.o0(x8.H1(d0Var.B)));
                        } else {
                            string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(d0Var.f166336r ? R.string.f49201ka3 : R.string.kad);
                        }
                        String str2 = string;
                        String strH1 = d0Var.f166334q.h1();
                        if (d0Var.f166337s) {
                            int i19 = i8.f183483g2;
                            str = "voip_content_video";
                        } else {
                            int i26 = i8.f183483g2;
                            str = "voip_content_voice";
                        }
                        c2.f(strH1, str, d0Var.f166336r ? 1 : 0, 6, str2, false, new di5.l() { // from class: com.tencent.mm.plugin.voip.model.NewVoipMgr$9
                            @Override // di5.l
                            public Object invoke(Object obj) {
                                d0Var.t0(1);
                                return null;
                            }
                        });
                        if (d0Var.f166336r && !nd4.n0.h(d0Var.f166322e.f310485a)) {
                            yc4.v.fa().c();
                        }
                        yc4.v.fa().s(4);
                        d0Var.C0(4107);
                        d0Var.k0();
                        d0Var.R = true;
                        yc4.v.fa().A(2, 1);
                        d0Var.U = false;
                    } else if (i17 == 0) {
                        if (i18 == 1 || i18 == 2) {
                            d0Var.N = System.currentTimeMillis();
                        }
                        d0Var.S = 0;
                        yc4.v.fa().A(2, 1);
                        if (d0Var.f166320J) {
                            if (d0Var.A != null && nd4.n0.h(d0Var.f166322e.f310485a)) {
                                jt.r0 info = d0Var.A;
                                nd4.m0 m0Var = (nd4.m0) zVar;
                                m0Var.getClass();
                                kotlin.jvm.internal.o.g(info, "info");
                                m0Var.m(info);
                            } else if (((jk.g) ((jt.s0) bv4.n0.c(jt.s0.class))).Ba()) {
                                jt.r0 r0Var = new jt.r0(4, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.a6m), 3);
                                nd4.m0 m0Var2 = (nd4.m0) zVar;
                                m0Var2.getClass();
                                m0Var2.m(r0Var);
                            } else if (((jk.g) ((jt.s0) bv4.n0.c(jt.s0.class))).Ia()) {
                                jt.r0 r0Var2 = new jt.r0(3, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.a6o), 3);
                                nd4.m0 m0Var3 = (nd4.m0) zVar;
                                m0Var3.getClass();
                                m0Var3.m(r0Var2);
                            }
                            d0Var.f166320J = false;
                            d0Var.U = false;
                        }
                    }
                    ((nd4.m0) zVar).f310474v = d0Var.U;
                }
            }
        });
    }

    @Override // ha0.f
    public void b(Intent intent) {
    }

    @Override // ha0.f
    public void onSignalStrengthsChanged(SignalStrength signalStrength) {
    }
}
