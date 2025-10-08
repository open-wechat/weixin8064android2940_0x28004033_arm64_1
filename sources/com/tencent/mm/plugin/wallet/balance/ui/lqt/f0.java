package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.app.Dialog;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.pb0;
import wq4.y45;

/* loaded from: classes10.dex */
public class f0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Dialog f168148a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WalletLqtBeforeSaveUI f168149b;

    public f0(WalletLqtBeforeSaveUI walletLqtBeforeSaveUI, Dialog dialog) {
        this.f168149b = walletLqtBeforeSaveUI;
        this.f168148a = dialog;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtBeforeSaveUI", "on qryusrfunddetail finish, errType: %s, errCode: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        this.f168148a.dismiss();
        int i16 = fVar.f66520a;
        WalletLqtBeforeSaveUI walletLqtBeforeSaveUI = this.f168149b;
        if (i16 == 0 && fVar.f66521b == 0) {
            y45 y45Var = (y45) fVar.f66523d;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtBeforeSaveUI", "on qryusrfunddetail finsih, retcode: %s, retmsg: %s", Integer.valueOf(y45Var.f414897d), y45Var.f414898e);
            if (y45Var.f414897d == 0) {
                com.tencent.mm.plugin.wallet.balance.model.lqt.b3.c(y45Var.f414915s1);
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
                ((com.tencent.mm.plugin.wallet.balance.model.lqt.z0) new y55.i().a(walletLqtBeforeSaveUI.getContext(), com.tencent.mm.plugin.wallet.balance.model.lqt.z0.class)).f167732e.b(y45Var.C, 1);
                Intent intent = new Intent(walletLqtBeforeSaveUI.getContext(), (Class<?>) WalletLqtSaveFetchUI.class);
                intent.putExtra("lqt_save_fund_code", y45Var.f414912r);
                intent.putExtra("lqt_save_fetch_mode", 1);
                intent.putExtra("lqt_is_show_protocol", y45Var.f414906o == 1);
                intent.putExtra("lqt_is_agree_protocol", y45Var.f414907p == 1);
                intent.putStringArrayListExtra("lqt_protocol_list", arrayList);
                intent.putExtra("lqt_profile_wording", y45Var.f414930z);
                intent.putExtra("lqt_account_type", y45Var.C);
                intent.putExtra("lqt_fund_spid", y45Var.D);
                if (!((mq4.p) bv4.n0.c(mq4.p.class)).startLqtSaveUseCase(walletLqtBeforeSaveUI.getContext(), intent, new e0(this))) {
                    WalletLqtBeforeSaveUI walletLqtBeforeSaveUI2 = this.f168149b;
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(intent);
                    Collections.reverse(arrayList2);
                    ie0.a.d(walletLqtBeforeSaveUI2, arrayList2.toArray(), "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtBeforeSaveUI$1", "call", "(Lcom/tencent/mm/modelbase/Cgi$CgiBack;)Ljava/lang/Void;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    walletLqtBeforeSaveUI2.startActivity((Intent) arrayList2.get(0));
                    ie0.a.f(walletLqtBeforeSaveUI2, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtBeforeSaveUI$1", "call", "(Lcom/tencent/mm/modelbase/Cgi$CgiBack;)Ljava/lang/Void;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                }
                walletLqtBeforeSaveUI.setResult(-1);
            }
        }
        walletLqtBeforeSaveUI.finish();
        return null;
    }
}
