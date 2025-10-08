package com.tencent.mm.plugin.wallet.pay.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import java.util.ArrayList;
import java.util.Collections;
import r53.i3;

/* loaded from: classes10.dex */
public class m1 {

    /* renamed from: a */
    public final /* synthetic */ WalletPayUI f168772a;

    public m1(WalletPayUI walletPayUI) {
        this.f168772a = walletPayUI;
    }

    public void a() {
        int i16;
        WalletPayUI walletPayUI = this.f168772a;
        walletPayUI.f168694J.removeAllViews();
        int i17 = walletPayUI.f168698h;
        if (i17 == 0) {
            i17 = 0;
        } else if (!walletPayUI.f168719w) {
            i17 = 1;
        }
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -2);
        for (int i18 = 0; i18 < i17; i18++) {
            View viewInflate = ((LayoutInflater) walletPayUI.getSystemService("layout_inflater")).inflate(R.layout.d7s, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(R.id.pdg);
            TextView textView2 = (TextView) viewInflate.findViewById(R.id.pe3);
            Orders.Commodity commodity = (Orders.Commodity) ((ArrayList) walletPayUI.f168696f.M).get(i18);
            PayInfo payInfo = walletPayUI.f168717v;
            String strL2 = "";
            if (payInfo != null && ((i16 = payInfo.f181649e) == 32 || i16 == 33 || i16 == 31 || i16 == 48)) {
                String string = payInfo.f181662u.getString("extinfo_key_1", "");
                if (x8.K0(string)) {
                    m2.e(walletPayUI.f168695e, "userName is null ,scene is MMPAY_PAY_SCENE_TRANSFER", null);
                } else {
                    rg0.j1.i();
                    d3 d3VarQ = ((u1) ((i3) rg0.j1.s(i3.class))).fa().q(string);
                    if (d3VarQ != null) {
                        strL2 = d3VarQ.l2();
                    } else {
                        m2.e(walletPayUI.f168695e, "can not found contact for user::" + string + "", null);
                    }
                }
            }
            if (commodity != null) {
                if (!x8.K0(strL2)) {
                    textView2.setText(strL2);
                    textView2.setVisibility(0);
                    ((TextView) viewInflate.findViewById(R.id.pe4)).setVisibility(0);
                } else if (x8.K0(commodity.f169676g)) {
                    ((TextView) viewInflate.findViewById(R.id.pe4)).setVisibility(8);
                    textView2.setVisibility(8);
                } else {
                    textView2.setText(commodity.f169676g);
                    textView2.setVisibility(0);
                    ((TextView) viewInflate.findViewById(R.id.pe4)).setVisibility(0);
                }
                if (x8.K0(commodity.f169677h)) {
                    ((TextView) viewInflate.findViewById(R.id.pdi)).setVisibility(8);
                    textView.setVisibility(8);
                } else {
                    textView.setText(commodity.f169677h);
                    textView.setVisibility(8);
                    ((TextView) viewInflate.findViewById(R.id.pdi)).setVisibility(8);
                }
                if (x8.K0(strL2) && x8.K0(commodity.f169676g)) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(viewInflate, arrayList.toArray(), "com/tencent/mm/plugin/wallet/pay/ui/WalletPayUI$OrderInfoAdapter", "getView", "(I)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewInflate.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewInflate, "com/tencent/mm/plugin/wallet/pay/ui/WalletPayUI$OrderInfoAdapter", "getView", "(I)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewInflate, arrayList2.toArray(), "com/tencent/mm/plugin/wallet/pay/ui/WalletPayUI$OrderInfoAdapter", "getView", "(I)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewInflate.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewInflate, "com/tencent/mm/plugin/wallet/pay/ui/WalletPayUI$OrderInfoAdapter", "getView", "(I)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
            viewInflate.setLayoutParams(layoutParams);
            viewInflate.measure(-2, -2);
            walletPayUI.f168694J.addView(viewInflate);
        }
    }
}
