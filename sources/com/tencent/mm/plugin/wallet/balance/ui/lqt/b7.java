package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.pb0;
import wq4.zm4;

/* loaded from: classes10.dex */
public class b7 implements com.tencent.mm.wallet_core.ui.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zm4 f168090a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WalletLqtSaveFetchUI f168091b;

    public b7(WalletLqtSaveFetchUI walletLqtSaveFetchUI, zm4 zm4Var) {
        this.f168091b = walletLqtSaveFetchUI;
        this.f168090a = zm4Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z
    public void onClick(View view) {
        LinkedList linkedList;
        String str;
        int i16 = WalletLqtSaveFetchUI.L1;
        WalletLqtSaveFetchUI walletLqtSaveFetchUI = this.f168091b;
        walletLqtSaveFetchUI.getClass();
        zm4 zm4Var = this.f168090a;
        if (zm4Var == null || (linkedList = zm4Var.f416208i) == null || linkedList.isEmpty()) {
            return;
        }
        Iterator it = linkedList.iterator();
        String str2 = "";
        String str3 = "";
        while (it.hasNext()) {
            pb0 pb0Var = (pb0) it.next();
            if (pb0Var != null && (str = pb0Var.f407255d) != null) {
                str3 = pb0Var.f407256e;
                str2 = str;
            }
        }
        com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(walletLqtSaveFetchUI.getContext(), 2, 3);
        o3Var.w(walletLqtSaveFetchUI.getResources().getString(R.string.f46425vi));
        o3Var.v(1);
        o3Var.F = new f7(walletLqtSaveFetchUI, o3Var);
        View viewInflate = View.inflate(walletLqtSaveFetchUI.getContext(), R.layout.btb, null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.gwd);
        if (!x8.K0(str2)) {
            textView.setText(str2);
        }
        textView.getPaint().setFakeBoldText(true);
        o3Var.r(viewInflate);
        View viewInflate2 = View.inflate(walletLqtSaveFetchUI.getContext(), R.layout.bta, null);
        TextView textView2 = (TextView) viewInflate2.findViewById(R.id.gw8);
        if (!x8.K0(str3)) {
            textView2.setText(str3);
        }
        o3Var.j(viewInflate2);
        o3Var.A();
    }
}
