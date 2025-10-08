package com.tencent.mm.plugin.wallet.balance.ui;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import tw4.g4;

/* loaded from: classes10.dex */
public class i1 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBalanceSaveUI f167874d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(WalletBalanceSaveUI walletBalanceSaveUI) {
        super(false);
        this.f167874d = walletBalanceSaveUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) throws Resources.NotFoundException {
        WalletBalanceSaveUI walletBalanceSaveUI = this.f167874d;
        walletBalanceSaveUI.A.clear();
        ye4.d dVar = walletBalanceSaveUI.f167816u;
        if (dVar != null && dVar.a()) {
            m2.j("MicroMsg.WalletBalanceSaveUI", "mmBottomSheet != null && mmBottomSheet.isShowing(),dont show bottomSheet", null);
            return;
        }
        walletBalanceSaveUI.f167816u = new ye4.d(walletBalanceSaveUI);
        List linkedList = walletBalanceSaveUI.f167804f;
        if (linkedList == null) {
            linkedList = new LinkedList();
        }
        int size = linkedList.size();
        for (int i16 = 0; i16 < linkedList.size(); i16++) {
            Bankcard bankcard = (Bankcard) linkedList.get(i16);
            if (walletBalanceSaveUI.f167805g != null && !x8.K0(bankcard.field_bindSerial) && walletBalanceSaveUI.f167805g.field_bindSerial.equals(bankcard.field_bindSerial)) {
                size = i16;
            }
        }
        if (walletBalanceSaveUI.f167805g == null) {
            size = -1;
        }
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_payment_select_remove_confirm_button_android, false);
        walletBalanceSaveUI.f167816u.f435242c = new n1(walletBalanceSaveUI, linkedList);
        g4 g4Var = new g4(walletBalanceSaveUI);
        g4Var.r(0, walletBalanceSaveUI.getString(R.string.kfk), null, walletBalanceSaveUI.getResources().getDrawable(R.raw.icons_outlined_pay_cards), walletBalanceSaveUI.getResources().getColor(R.color.FG_2), false);
        if (zNa) {
            g4Var.t(1, "", true);
        }
        ye4.d dVar2 = walletBalanceSaveUI.f167816u;
        o1 o1Var = new o1(walletBalanceSaveUI);
        dVar2.f435246g = g4Var;
        dVar2.f435244e = o1Var;
        if (zNa) {
            dVar2.f435243d = new p1(walletBalanceSaveUI, linkedList);
        } else {
            dVar2.f435240a.F = new q1(walletBalanceSaveUI, linkedList);
        }
        View viewInflate = View.inflate(walletBalanceSaveUI, R.layout.btw, null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.ixu);
        textView.setText(R.string.kef);
        oj.o0(textView.getPaint(), 0.8f);
        View viewFindViewById = viewInflate.findViewById(R.id.cx_);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/wallet/balance/ui/WalletBalanceSaveUI", "showBankcardList", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/wallet/balance/ui/WalletBalanceSaveUI", "showBankcardList", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewInflate.findViewById(R.id.iwt).setOnClickListener(new r1(walletBalanceSaveUI));
        viewInflate.findViewById(R.id.iwt).setContentDescription(walletBalanceSaveUI.getString(R.string.kdv));
        ye4.d dVar3 = walletBalanceSaveUI.f167816u;
        dVar3.f435240a.s(viewInflate);
        dVar3.f435249j = viewInflate;
        ye4.d dVar4 = walletBalanceSaveUI.f167816u;
        dVar4.f435252m = size;
        dVar4.f435251l = true;
        if (zNa) {
            dVar4.f435250k = false;
        } else {
            dVar4.f435250k = true;
        }
        dVar4.f435240a.w(walletBalanceSaveUI.getResources().getString(R.string.kl_));
        walletBalanceSaveUI.f167816u.d();
        x3.i(new s1(walletBalanceSaveUI, textView), 500L);
        walletBalanceSaveUI.showCircleStWcKb();
    }
}
