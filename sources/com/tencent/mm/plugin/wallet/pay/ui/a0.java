package com.tencent.mm.plugin.wallet.pay.ui;

import android.content.res.Resources;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.plugin.wallet_core.ui.a4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes10.dex */
public class a0 implements a4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f168728a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WalletPayDeductUI f168729b;

    public a0(WalletPayDeductUI walletPayDeductUI, List list) {
        this.f168729b = walletPayDeductUI;
        this.f168728a = list;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.a4
    public void onClick(View view) throws Resources.NotFoundException {
        int i16;
        WalletPayDeductUI walletPayDeductUI = this.f168729b;
        AppCompatActivity context = walletPayDeductUI.getContext();
        String str = walletPayDeductUI.f168684q;
        Bankcard bankcard = walletPayDeductUI.f168686s;
        z zVar = new z(this);
        LinkedList linkedList = new LinkedList();
        List<Bankcard> list = this.f168728a;
        if ((list == null || list.size() == 0) && x8.K0(null)) {
            m2.s("MicroMsg.WalletDialogHelper", "hy: bankcard list is null and should not show new", null);
            return;
        }
        int i17 = 0;
        if (list != null && list.size() != 0) {
            int i18 = 0;
            for (Bankcard bankcard2 : list) {
                linkedList.add(bankcard2.field_desc);
                if (bankcard != null && bankcard.equals(bankcard2)) {
                    i17 = i18;
                }
                i18++;
            }
            if (!x8.K0(null)) {
                linkedList.add(null);
                if (bankcard == null) {
                    i16 = i18;
                }
            }
            tw4.e1.R(context, str, linkedList, i16, null, zVar);
        }
        m2.j("MicroMsg.WalletDialogHelper", "hy: no bankcard show new only", null);
        linkedList.add(null);
        i16 = i17;
        tw4.e1.R(context, str, linkedList, i16, null, zVar);
    }
}
