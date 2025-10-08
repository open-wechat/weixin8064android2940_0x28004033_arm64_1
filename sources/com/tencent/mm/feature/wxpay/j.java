package com.tencent.mm.feature.wxpay;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.lifecycle.c1;
import bv4.n0;
import bv4.w;
import cc.q;
import com.tencent.mm.framework.app.UIPageFragmentActivity;
import com.tencent.mm.plugin.luckymoney.model.p3;
import com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI;
import com.tencent.mm.plugin.remittance.mobile.ui.BankMobileRemittanceChooseUI;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.WalletPreferenceUI;
import gl.sb;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import lt4.h0;
import lt4.i0;
import lt4.v;
import rg0.j1;

@cv4.b
/* loaded from: classes10.dex */
public class j extends w implements gc0.n, gc0.m {

    /* renamed from: d */
    public final IListener f63883d = new WxPayFeatureService$1(this, j1.b().f345549g);

    public void aa() {
        c1 c1VarA;
        m2.j("MicroMsg.WalletLedger", "clearLedgerData", null);
        i0 i0Var = sb.f252515p;
        i0Var.getClass();
        if (i0Var instanceof v) {
            throw new IllegalArgumentException("Not support multi table delete");
        }
        String table = i0Var.f300486a;
        o.g(table, "table");
        synchronized (ug0.k.f372755i) {
            j1.b().c();
            if (!ug0.k.class.isAssignableFrom(of4.b.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(j1.b().f345549g, new ug0.h()).a(of4.b.class);
        }
        ht4.i0 i0VarL2 = ((of4.b) c1VarA).L2();
        if (i0VarL2 != null) {
            i0VarL2.delete(table, null, null);
        }
    }

    public void da(Context context, HashMap map) {
        ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) n0.c(qm4.f.class))).getClass();
        p3.b();
        p3.d();
        ((HashMap) i13.g.f266207c).clear();
        Intent intent = new Intent();
        intent.putExtra("Chat_User", "1@fackuser");
        intent.putExtra("key_red_packet_preview_extraInfo", map);
        intent.putExtra("finish_direct", true);
        oq4.l.u(context, ".ui.chatting.ChattingUI", intent, null);
    }

    public void fa(String str) {
        c1 c1VarA;
        if (x8.K0(str)) {
            return;
        }
        h0 h0VarJ = sb.f252517r.j(str);
        i0 i0Var = sb.f252515p;
        i0Var.getClass();
        if (i0Var instanceof v) {
            throw new IllegalArgumentException("Not support multi table delete");
        }
        String table = i0Var.f300486a;
        lt4.e eVar = (lt4.e) h0VarJ;
        String strC = eVar.c();
        String[] strArrE = eVar.e();
        o.g(table, "table");
        synchronized (ug0.k.f372755i) {
            j1.b().c();
            if (!ug0.k.class.isAssignableFrom(of4.b.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(j1.b().f345549g, new ug0.h()).a(of4.b.class);
        }
        ht4.i0 i0VarL2 = ((of4.b) c1VarA).L2();
        m2.j("MicroMsg.WalletLedger", "try delete record talker:%s ret:%s", str, Integer.valueOf(i0VarL2 != null ? i0VarL2.delete(table, strC, strArrE) : -1));
    }

    public boolean ga(Activity activity) {
        if (activity != null) {
            if (!(activity instanceof WalletBaseUI)) {
                ((q) ((dc.n) n0.c(dc.n.class))).getClass();
                if ((activity instanceof UIPageFragmentActivity) || (activity instanceof WalletPreferenceUI) || (activity instanceof LuckyMoneyBaseUI) || (activity instanceof BankMobileRemittanceChooseUI)) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        m2.j("MicroMsg.WxPayFeatureService", "onAccountInitialized call alive", null);
        this.f63883d.alive();
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        m2.j("MicroMsg.WxPayFeatureService", "onAccountReleased call dead", null);
        this.f63883d.dead();
    }
}
