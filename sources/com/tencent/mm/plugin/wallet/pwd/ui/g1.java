package com.tencent.mm.plugin.wallet.pwd.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes10.dex */
public class g1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletLuckyMoneyRefundWayUI f168986d;

    public g1(WalletLuckyMoneyRefundWayUI walletLuckyMoneyRefundWayUI) {
        this.f168986d = walletLuckyMoneyRefundWayUI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v6, types: [android.view.ViewGroup$MarginLayoutParams] */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/pwd/ui/WalletLuckyMoneyRefundWayUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ViewGroup viewGroup = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLuckyMoneyRefundWayUI", "mOriginWay click!!", null);
        WalletLuckyMoneyRefundWayUI walletLuckyMoneyRefundWayUI = this.f168986d;
        xe4.f fVar = walletLuckyMoneyRefundWayUI.f168902m;
        g2 g2Var = new g2(walletLuckyMoneyRefundWayUI, fVar);
        View viewInflate = View.inflate(walletLuckyMoneyRefundWayUI, R.layout.d83, null);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.m7j);
        if (fVar.f422888j.size() > 0) {
            Iterator it = fVar.f422888j.iterator();
            int i16 = 0;
            int i17 = 0;
            while (it.hasNext()) {
                xe4.g gVar = (xe4.g) it.next();
                i17++;
                View viewInflate2 = View.inflate(walletLuckyMoneyRefundWayUI, R.layout.d84, viewGroup);
                linearLayout.addView(viewInflate2);
                if (i17 != 1) {
                    LinearLayout.LayoutParams marginLayoutParams = (LinearLayout.LayoutParams) viewInflate2.getLayoutParams();
                    if (!(marginLayoutParams instanceof ViewGroup.MarginLayoutParams)) {
                        marginLayoutParams = new ViewGroup.MarginLayoutParams((ViewGroup.LayoutParams) marginLayoutParams);
                    }
                    marginLayoutParams.setMargins(i16, is4.a.b(walletLuckyMoneyRefundWayUI, 24), i16, i16);
                    viewInflate2.setLayoutParams(marginLayoutParams);
                }
                ImageView imageView = (ImageView) viewInflate2.findViewById(R.id.h5n);
                TextView textView = (TextView) viewInflate2.findViewById(R.id.obc);
                TextView textView2 = (TextView) viewInflate2.findViewById(R.id.nrk);
                if (x8.K0(gVar.f422893d)) {
                    vu0.a.b().h(gVar.f422892c, imageView, new wu0.f().a());
                } else {
                    vu0.a aVarB = vu0.a.b();
                    String str = gVar.f422892c;
                    wu0.f fVar2 = new wu0.f();
                    fVar2.f417287h = gVar.f422893d;
                    aVarB.h(str, imageView, fVar2.a());
                }
                textView.setText(gVar.f422890a);
                textView2.setText(gVar.f422891b);
                viewGroup = null;
                i16 = 0;
            }
        }
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(walletLuckyMoneyRefundWayUI);
        r1Var.t(fVar.f422887i);
        r1Var.d(viewInflate);
        r1Var.n(walletLuckyMoneyRefundWayUI.getString(R.string.kr5));
        r1Var.k(walletLuckyMoneyRefundWayUI.getResources().getColor(R.color.aa6));
        r1Var.l(new f2(g2Var));
        r1Var.o();
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/pwd/ui/WalletLuckyMoneyRefundWayUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
