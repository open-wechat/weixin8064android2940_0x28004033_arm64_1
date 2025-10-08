package com.tencent.mm.plugin.luckymoney.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;
import java.util.HashMap;

/* loaded from: classes10.dex */
public final class vc extends UIComponent {

    /* renamed from: d */
    public static final nc f138919d = new nc(null);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vc(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public final void B3(boolean z16) {
        if (C3()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewPrepareUIDefualtRedPacketSkinUIC", "[doRefreshSourceMac] do DefaultRedPacketSkinCgi", null);
            D3(5, z16);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewPrepareUIDefualtRedPacketSkinUIC", "[doRefreshSourceMac] do config", null);
        AppCompatActivity activity = getActivity();
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = activity instanceof LuckyMoneyNewPrepareUI ? (LuckyMoneyNewPrepareUI) activity : null;
        if (luckyMoneyNewPrepareUI != null) {
            luckyMoneyNewPrepareUI.S6(z16);
        }
    }

    public final boolean C3() {
        ((pb0.s3) ((qb0.g0) bv4.n0.c(qb0.g0.class))).getClass();
        if (!com.tencent.mm.plugin.luckymoney.model.z4.s()) {
            return com.tencent.mm.plugin.luckymoney.model.m.f136780e.d();
        }
        return false;
    }

    public final void D3(int i16, boolean z16) {
        com.tencent.mm.protobuf.g gVarB;
        com.tencent.mm.plugin.luckymoney.model.g0 g0VarC;
        oh5.f0 f0Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewPrepareUIDefualtRedPacketSkinUIC", "[startGetDefaultRedPacketSkinCgi] show loading: " + z16, null);
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewPrepareUIDefualtRedPacketSkinUIC", "[startGetDefaultRedPacketSkinCgi] need show loading", null);
            AppCompatActivity activity = getActivity();
            LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = activity instanceof LuckyMoneyNewPrepareUI ? (LuckyMoneyNewPrepareUI) activity : null;
            if (luckyMoneyNewPrepareUI != null) {
                luckyMoneyNewPrepareUI.P6();
            }
            AppCompatActivity activity2 = getActivity();
            LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI2 = activity2 instanceof LuckyMoneyNewPrepareUI ? (LuckyMoneyNewPrepareUI) activity2 : null;
            if (luckyMoneyNewPrepareUI2 != null) {
                luckyMoneyNewPrepareUI2.f137590t = com.tencent.mm.plugin.luckymoney.model.z4.F(getActivity(), true);
            }
        }
        if (!C3() || (g0VarC = com.tencent.mm.plugin.luckymoney.model.m.f136780e.c()) == null) {
            gVarB = null;
        } else {
            com.tencent.mm.plugin.luckymoney.model.l0 l0Var = g0VarC.f136651d;
            if (l0Var != null) {
                int i17 = l0Var.f136770s;
                if (i17 <= 0 || i17 <= com.tencent.mm.plugin.luckymoney.model.z4.h() / 1000) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewPrepareUIDefualtRedPacketSkinUIC", "[startGetDefualtRedPacketSkinCgi] local cache expired", null);
                    gVarB = null;
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewPrepareUIDefualtRedPacketSkinUIC", "[startGetDefualtRedPacketSkinCgi] has local cache", null);
                    gVarB = com.tencent.mm.protobuf.g.b(ah0.v.C(g0VarC));
                }
                f0Var = oh5.f0.f319900a;
            } else {
                gVarB = null;
                f0Var = null;
            }
            if (f0Var == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewPrepareUIDefualtRedPacketSkinUIC", "[startGetDefualtRedPacketSkinCgi] respCache.showSource is null", null);
            }
        }
        if (i16 == 0) {
            String stringExtra = getActivity().getIntent().getStringExtra("key_username");
            HashMap map = com.tencent.mm.plugin.luckymoney.model.z4.f137047a;
            if (nt0.b2.Q(stringExtra)) {
                i16 = 4;
            } else {
                AppCompatActivity activity3 = getActivity();
                LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI3 = activity3 instanceof LuckyMoneyNewPrepareUI ? (LuckyMoneyNewPrepareUI) activity3 : null;
                if (luckyMoneyNewPrepareUI3 != null && luckyMoneyNewPrepareUI3.Z == 3) {
                    i16 = 3;
                } else {
                    ((pb0.s3) ((qb0.g0) bv4.n0.c(qb0.g0.class))).getClass();
                    i16 = com.tencent.mm.plugin.luckymoney.model.z4.s() ? 0 : 2;
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewPrepareUIDefualtRedPacketSkinUIC", "[startGetDefaultRedPacketSkinCgi] do get cgi, scene: " + i16 + " \uff080\uff1aunknown\u3001 1\uff1ah5\u3001 2\uff1anormal\u3001 3\uff1aLive\u3001 4: union\u3001 5\uff1arefresh\uff09", null);
        ma5.g gVarJ = new com.tencent.mm.plugin.luckymoney.model.e(gVarB, i16).j();
        AppCompatActivity activity4 = getActivity();
        gVarJ.m(activity4 instanceof LuckyMoneyNewPrepareUI ? (LuckyMoneyNewPrepareUI) activity4 : null);
        gVarJ.K(new uc(z16, this));
    }
}
