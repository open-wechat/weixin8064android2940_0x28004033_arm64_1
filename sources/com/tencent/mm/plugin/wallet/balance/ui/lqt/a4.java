package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes10.dex */
public class a4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletLqtPlanAddUI f168072d;

    public a4(WalletLqtPlanAddUI walletLqtPlanAddUI) {
        this.f168072d = walletLqtPlanAddUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtPlanAddUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = WalletLqtPlanAddUI.f167957l1;
        WalletLqtPlanAddUI walletLqtPlanAddUI = this.f168072d;
        walletLqtPlanAddUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanAddUI", "show bankcard menu", null);
        if (walletLqtPlanAddUI.f167975x.isShown()) {
            walletLqtPlanAddUI.hideWcKb();
        }
        ye4.d dVar = walletLqtPlanAddUI.f167967p0;
        if (dVar == null || !dVar.a()) {
            walletLqtPlanAddUI.f167967p0 = new ye4.d(walletLqtPlanAddUI);
            boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_payment_select_remove_confirm_button_android, false);
            List linkedList = walletLqtPlanAddUI.H;
            if (linkedList == null) {
                linkedList = new LinkedList();
            }
            int size = linkedList.size();
            Bankcard bankcardT6 = walletLqtPlanAddUI.T6(walletLqtPlanAddUI.f167958J.f403514h);
            if (bankcardT6 != null && !x8.K0(bankcardT6.field_bindSerial)) {
                for (int i17 = 0; i17 < linkedList.size(); i17++) {
                    if (bankcardT6.field_bindSerial.equals(((Bankcard) linkedList.get(i17)).field_bindSerial)) {
                        size = i17;
                    }
                }
            }
            if (bankcardT6 == null) {
                size = -1;
            }
            walletLqtPlanAddUI.f167967p0.f435242c = new b3(walletLqtPlanAddUI, linkedList);
            tw4.g4 g4Var = new tw4.g4(walletLqtPlanAddUI);
            g4Var.r(0, walletLqtPlanAddUI.getString(R.string.kpz), null, walletLqtPlanAddUI.getResources().getDrawable(R.raw.icons_outlined_pay_cards), walletLqtPlanAddUI.getResources().getColor(R.color.FG_2), false);
            if (zNa) {
                g4Var.t(1, "", true);
            }
            ye4.d dVar2 = walletLqtPlanAddUI.f167967p0;
            c3 c3Var = new c3(walletLqtPlanAddUI);
            dVar2.f435246g = g4Var;
            dVar2.f435244e = c3Var;
            if (zNa) {
                dVar2.f435243d = new d3(walletLqtPlanAddUI, linkedList);
            } else {
                dVar2.f435240a.F = new e3(walletLqtPlanAddUI, linkedList);
            }
            View viewInflate = View.inflate(walletLqtPlanAddUI, R.layout.btw, null);
            TextView textView = (TextView) viewInflate.findViewById(R.id.ixu);
            textView.setText(R.string.kpx);
            oj.o0(textView.getPaint(), 0.8f);
            View viewFindViewById = viewInflate.findViewById(R.id.cx_);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtPlanAddUI", "showBankcardListMenu", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtPlanAddUI", "showBankcardListMenu", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewInflate.findViewById(R.id.iwt).setOnClickListener(new g3(walletLqtPlanAddUI));
            viewInflate.findViewById(R.id.iwt).setContentDescription(walletLqtPlanAddUI.getString(R.string.kdv));
            ye4.d dVar3 = walletLqtPlanAddUI.f167967p0;
            dVar3.f435240a.s(viewInflate);
            dVar3.f435249j = viewInflate;
            ye4.d dVar4 = walletLqtPlanAddUI.f167967p0;
            dVar4.f435252m = size;
            dVar4.f435251l = true;
            if (zNa) {
                dVar4.f435250k = false;
            } else {
                dVar4.f435250k = true;
            }
            dVar4.f435240a.w(walletLqtPlanAddUI.getResources().getString(R.string.kl_));
            walletLqtPlanAddUI.f167967p0.d();
            com.tencent.mm.sdk.platformtools.x3.i(new h3(walletLqtPlanAddUI, textView), 500L);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanAddUI", "mmBottomSheet != null && mmBottomSheet.isShowing(),dont show bottomSheet", null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtPlanAddUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
