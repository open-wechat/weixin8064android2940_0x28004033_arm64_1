package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.api.WeAppOpenDeclarePromptBundle;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import wq4.ei6;
import wq4.xv3;
import wq4.yv3;
import wq4.zv3;

/* loaded from: classes10.dex */
public class k2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zv3 f168215d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ yv3 f168216e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WalletLqtDetailUI f168217f;

    public k2(WalletLqtDetailUI walletLqtDetailUI, zv3 zv3Var, yv3 yv3Var) {
        this.f168217f = walletLqtDetailUI;
        this.f168215d = zv3Var;
        this.f168216e = yv3Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        xv3 xv3Var;
        xv3 xv3Var2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$54", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.c(29559, "14", Long.valueOf(System.currentTimeMillis()));
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_WALLET_LQT_LCT_SHOW_FIRST_TIPS_BOOLEAN_SYNC;
        boolean zBooleanValue = ((Boolean) r2VarD.m(y2Var, Boolean.FALSE)).booleanValue();
        zv3 zv3Var = this.f168215d;
        ei6 ei6Var = zv3Var.f416404h;
        if (ei6Var == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$54", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        int i16 = ei6Var.f398223e;
        yv3 yv3Var = this.f168216e;
        WalletLqtDetailUI walletLqtDetailUI = this.f168217f;
        if (i16 == 2) {
            if (!x8.K0(ei6Var.f398222d)) {
                Intent intent = new Intent();
                intent.putExtra("rawUrl", zv3Var.f416404h.f398222d);
                intent.putExtra("showShare", true);
                intent.putExtra(com.tencent.mm.ui.x2.f199149r, true);
                if (!zBooleanValue && (xv3Var2 = yv3Var.f415564f.f395140f) != null) {
                    intent.putExtra("key_first_tips", xv3Var2.f414665e);
                    intent.putExtra("key_first_tips_title", yv3Var.f415564f.f395140f.f414664d);
                }
                com.tencent.mm.wallet_core.ui.r1.W(walletLqtDetailUI.getContext(), intent);
                if (!zBooleanValue) {
                    rg0.j1.u().d().x(y2Var, Boolean.TRUE);
                }
                g0Var.c(21309, 2, 2, zv3Var.f416405i, zv3Var.f416406m, zv3Var.f416407n, zv3Var.f416408o, 2);
            }
        } else if (i16 == 3 && !x8.K0(ei6Var.f398224f) && !x8.K0(zv3Var.f416404h.f398222d)) {
            j11.w0 w0Var = new j11.w0();
            ei6 ei6Var2 = zv3Var.f416404h;
            w0Var.f275950a = ei6Var2.f398224f;
            w0Var.f275960f = ei6Var2.f398222d;
            w0Var.f275967k = 1061;
            if (!zBooleanValue && (xv3Var = yv3Var.f415564f.f395140f) != null) {
                String str = xv3Var.f414664d;
                String str2 = xv3Var.f414665e;
                String string = walletLqtDetailUI.getString(R.string.f46426vj);
                WeAppOpenDeclarePromptBundle weAppOpenDeclarePromptBundle = new WeAppOpenDeclarePromptBundle();
                weAppOpenDeclarePromptBundle.f70642f = str;
                weAppOpenDeclarePromptBundle.f70643g = str2;
                weAppOpenDeclarePromptBundle.f70644h = string;
                weAppOpenDeclarePromptBundle.f70645i = false;
                w0Var.B = weAppOpenDeclarePromptBundle;
            }
            ((oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ia(walletLqtDetailUI.getContext(), w0Var);
            if (!zBooleanValue) {
                rg0.j1.u().d().x(y2Var, Boolean.TRUE);
            }
            g0Var.c(21309, 2, 2, zv3Var.f416405i, zv3Var.f416406m, zv3Var.f416407n, zv3Var.f416408o, 2);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$54", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
