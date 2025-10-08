package com.tencent.mm.plugin.wallet_index.ui;

import android.app.Dialog;
import android.content.Intent;
import com.tencent.mm.plugin.wallet.balance.model.lqt.b3;
import com.tencent.mm.plugin.wallet.balance.model.lqt.z0;
import com.tencent.mm.plugin.wallet.balance.ui.lqt.WalletLqtSaveFetchUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.r1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.pb0;
import wq4.y45;

/* loaded from: classes10.dex */
public class e0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Dialog f171134a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f171135b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f171136c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletOpenViewProxyUI f171137d;

    public e0(WalletOpenViewProxyUI walletOpenViewProxyUI, Dialog dialog, String str, String str2) {
        this.f171137d = walletOpenViewProxyUI;
        this.f171134a = dialog;
        this.f171135b = str;
        this.f171136c = str2;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j("MicroMsg.WalletOpenViewProxyUI", "on qryusrfunddetail finish, errType: %s, errCode: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        WalletOpenViewProxyUI walletOpenViewProxyUI = this.f171137d;
        if (walletOpenViewProxyUI.isFinishing() || walletOpenViewProxyUI.isDestroyed()) {
            return null;
        }
        this.f171134a.dismiss();
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            y45 y45Var = (y45) fVar.f66523d;
            m2.j("MicroMsg.WalletOpenViewProxyUI", "on qryusrfunddetail finsih, retcode: %s, retmsg: %s", Integer.valueOf(y45Var.f414897d), y45Var.f414898e);
            if (y45Var.f414897d == 0) {
                b3.c(y45Var.f414915s1);
                ArrayList<String> arrayList = new ArrayList<>();
                LinkedList linkedList = y45Var.f414910q;
                if (linkedList != null && linkedList.size() > 0) {
                    Iterator it = linkedList.iterator();
                    while (it.hasNext()) {
                        pb0 pb0Var = (pb0) it.next();
                        if (!x8.K0(pb0Var.f407255d) && !x8.K0(pb0Var.f407257f)) {
                            arrayList.add(String.format("%s||%s", pb0Var.f407255d, pb0Var.f407257f));
                        }
                    }
                }
                z0 z0Var = (z0) new y55.i().a(walletOpenViewProxyUI.getContext(), z0.class);
                String str = this.f171135b;
                long jE1 = str.contains("amount") ? x8.E1((String) ((HashMap) walletOpenViewProxyUI.f171083g).get("amount")) : 0L;
                com.tencent.mm.plugin.wallet.balance.model.lqt.w0 w0Var = z0Var.f167733f;
                int i16 = y45Var.C;
                int iD1 = x8.D1((String) ((HashMap) walletOpenViewProxyUI.f171083g).get("entry_scene"), 0);
                w0Var.getClass();
                ((e65.q) e65.u.g(Integer.valueOf(i16), Integer.valueOf(iD1), Long.valueOf(jE1))).u(w0Var);
                Intent intent = new Intent(walletOpenViewProxyUI.getContext(), (Class<?>) WalletLqtSaveFetchUI.class);
                intent.putExtra("lqt_save_fund_code", y45Var.f414912r);
                intent.putExtra("lqt_save_fetch_mode", 1);
                intent.putExtra("lqt_is_show_protocol", y45Var.f414906o == 1);
                intent.putExtra("lqt_is_agree_protocol", y45Var.f414907p == 1);
                intent.putStringArrayListExtra("lqt_protocol_list", arrayList);
                intent.putExtra("lqt_profile_wording", y45Var.f414930z);
                intent.putExtra("lqt_account_type", y45Var.C);
                intent.putExtra("lqt_fund_spid", y45Var.D);
                intent.putExtra("operate_id", this.f171136c);
                if (str.contains("entry_scene")) {
                    intent.putExtra("entrance_type", x8.D1((String) ((HashMap) walletOpenViewProxyUI.f171083g).get("entry_scene"), 0));
                }
                if (str.contains("amount")) {
                    double d16 = jE1 / 100.0d;
                    intent.putExtra("fill_money", r1.o(d16));
                    intent.putExtra("limit_cashier_amount", d16);
                    intent.putExtra("outer_trans_money", r1.o(d16));
                }
                if (!((mq4.p) bv4.n0.c(mq4.p.class)).startLqtSaveUseCase(walletOpenViewProxyUI.getContext(), intent, new d0(this))) {
                    WalletOpenViewProxyUI walletOpenViewProxyUI2 = this.f171137d;
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(intent);
                    Collections.reverse(arrayList2);
                    ie0.a.d(walletOpenViewProxyUI2, arrayList2.toArray(), "com/tencent/mm/plugin/wallet_index/ui/WalletOpenViewProxyUI$10", "call", "(Lcom/tencent/mm/modelbase/Cgi$CgiBack;)Ljava/lang/Void;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    walletOpenViewProxyUI2.startActivity((Intent) arrayList2.get(0));
                    ie0.a.f(walletOpenViewProxyUI2, "com/tencent/mm/plugin/wallet_index/ui/WalletOpenViewProxyUI$10", "call", "(Lcom/tencent/mm/modelbase/Cgi$CgiBack;)Ljava/lang/Void;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                }
            }
        }
        walletOpenViewProxyUI.finish();
        return null;
    }
}
