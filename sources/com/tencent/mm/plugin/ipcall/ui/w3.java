package com.tencent.mm.plugin.ipcall.ui;

import android.content.Intent;
import android.util.Base64;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.util.ArrayList;
import wq4.is6;
import wq4.ns6;

/* loaded from: classes10.dex */
public class w3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ y3 f134583d;

    public w3(y3 y3Var) {
        this.f134583d = y3Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ipcall/ui/IPCallRechargeUI$RechargeAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        y3 y3Var = this.f134583d;
        IPCallRechargeUI iPCallRechargeUI = y3Var.f134609e;
        boolean z17 = false;
        if (com.tencent.mm.sdk.platformtools.a0.c()) {
            z16 = false;
        } else {
            com.tencent.mm.ui.widget.dialog.f0 f0Var = new com.tencent.mm.ui.widget.dialog.f0(iPCallRechargeUI);
            f0Var.d(R.string.g5y);
            f0Var.f(R.string.vj);
            f0Var.f198396b.E = new cz2.e();
            f0Var.h();
            z16 = true;
        }
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallRechargeUI", "onClick recharged, non gp version!", null);
            ie0.a.h(this, "com/tencent/mm/plugin/ipcall/ui/IPCallRechargeUI$RechargeAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        IPCallRechargeUI iPCallRechargeUI2 = y3Var.f134609e;
        int iIntValue = ((Integer) view.getTag()).intValue();
        int i16 = iPCallRechargeUI2.f134184m;
        if (i16 != -1) {
            switch (i16) {
                case 10233:
                    String string = iPCallRechargeUI2.getString(R.string.g5j);
                    if (!iPCallRechargeUI2.M6(string)) {
                        co.a.makeText(iPCallRechargeUI2, string, 0).show();
                        break;
                    }
                    break;
                case 10234:
                    String string2 = iPCallRechargeUI2.getString(R.string.g5d);
                    if (!iPCallRechargeUI2.M6(string2)) {
                        tw4.e1.F(iPCallRechargeUI2, string2, iPCallRechargeUI2.getString(R.string.g5l), true, null);
                        break;
                    }
                    break;
                case 10235:
                    String string3 = iPCallRechargeUI2.getString(R.string.g6j);
                    if (!iPCallRechargeUI2.M6(string3)) {
                        co.a.makeText(iPCallRechargeUI2, string3, 0).show();
                        break;
                    }
                    break;
                default:
                    String string4 = iPCallRechargeUI2.getString(R.string.g3y);
                    if (!iPCallRechargeUI2.M6(string4)) {
                        co.a.makeText(iPCallRechargeUI2, string4, 0).show();
                        break;
                    }
                    break;
            }
            z17 = true;
        }
        if (!z17) {
            iPCallRechargeUI2.f134185n = iIntValue;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallRechargeUI", "ProductId:%s, PackPrice:%s,Currency:%s, index:%d", iPCallRechargeUI2.f134179e[iIntValue], iPCallRechargeUI2.f134180f[iIntValue], iPCallRechargeUI2.f134181g[iIntValue], Integer.valueOf(iIntValue));
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(257L, 5L, 1L, true);
            zy2.f fVar = iPCallRechargeUI2.f134189r;
            fVar.d();
            if (iPCallRechargeUI2.f134192u.getItem(iIntValue) instanceof is6) {
                fVar.f448217e = ((is6) iPCallRechargeUI2.f134192u.getItem(iIntValue)).f401857g;
            }
            fVar.f448218f = iPCallRechargeUI2.f134181g[iIntValue];
            fVar.f448216d = iIntValue;
            fVar.f448222j = iPCallRechargeUI2.f134179e[iIntValue];
            Intent intent = new Intent();
            intent.putExtra("key_product_id", iPCallRechargeUI2.f134179e[iIntValue]);
            intent.putExtra("key_currency_type", iPCallRechargeUI2.f134181g[iIntValue]);
            intent.putExtra("key_price", iPCallRechargeUI2.f134181g[iIntValue] + iPCallRechargeUI2.f134180f[iIntValue]);
            intent.putExtra("key_force_google", true);
            if (iPCallRechargeUI2.f134192u.getItem(iIntValue) instanceof is6) {
                String str = ((is6) iPCallRechargeUI2.f134192u.getItem(iIntValue)).f401861n;
                if (!x8.K0(str)) {
                    com.tencent.mm.sdk.platformtools.m2.j("md5:%s", str, null);
                    ns6 ns6Var = new ns6();
                    ns6Var.f405984d = str;
                    try {
                        intent.putExtra("key_ext_info", Base64.encodeToString(ns6Var.toByteArray(), 2));
                    } catch (IOException e16) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.IPCallRechargeUI", e16.getMessage(), null);
                    }
                }
            }
            oq4.l.n(iPCallRechargeUI2, "wallet_index", ".ui.WalletIapUI", intent, 2001);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/ipcall/ui/IPCallRechargeUI$RechargeAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
