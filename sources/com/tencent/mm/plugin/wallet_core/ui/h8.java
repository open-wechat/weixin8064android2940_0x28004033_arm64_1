package com.tencent.mm.plugin.wallet_core.ui;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.model.FavorPayInfo;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class h8 implements k4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i8 f170288a;

    public h8(i8 i8Var) {
        this.f170288a = i8Var;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.k4
    public void a(FavorPayInfo favorPayInfo) {
        String str;
        String str2;
        String strM;
        String string;
        double d16;
        String str3;
        i8 i8Var = this.f170288a;
        n8 n8Var = i8Var.f170309f;
        n8Var.H = favorPayInfo;
        PayInfo payInfo = n8Var.X;
        com.tencent.mm.wallet_core.model.a2.a(payInfo == null ? 0 : payInfo.f181649e, payInfo == null ? "" : payInfo.f181654m, 15, favorPayInfo.f169635d);
        n8 n8Var2 = i8Var.f170309f;
        n8Var2.I = false;
        FavorPayInfo favorPayInfo2 = n8Var2.H;
        List listH = g0.h(favorPayInfo2.f169636e, favorPayInfo2.f169637f);
        FavorPayInfo favorPayInfo3 = n8Var2.H;
        favorPayInfo3.f169639h = "";
        boolean zJ = g0.j(favorPayInfo3, n8Var2.K);
        Context context = i8Var.f170307d;
        if (zJ) {
            n8Var2.I = true;
            if (((ArrayList) listH).size() == 0) {
                n8Var2.H.f169639h = context.getString(R.string.klp);
            } else {
                n8Var2.H.f169639h = context.getString(R.string.klq);
            }
            n8Var2.dismiss();
            m8 m8Var = n8Var2.f170502u;
            if (m8Var != null) {
                m8Var.a(n8Var2.f170501t.getText(), n8Var2.H, n8Var2.I);
                return;
            }
        }
        View view = n8Var2.f170504w;
        if (view != null) {
            view.setTag(n8Var2.H);
        }
        me4.l0 l0VarF = n8Var2.G.f(n8Var2.H.f169635d);
        Orders orders = i8Var.f170308e;
        me4.j0 j0Var = orders.N;
        double d17 = j0Var.f304551f;
        String str4 = null;
        if (l0VarF == null || l0VarF.f304575m <= 0.0d) {
            double d18 = j0Var.f304549d;
            str = null;
            str2 = null;
            strM = com.tencent.mm.wallet_core.ui.r1.m(d18);
            string = context.getString(R.string.kwr);
            d16 = d18;
        } else {
            d16 = l0VarF.f304571f;
            String strM2 = com.tencent.mm.wallet_core.ui.r1.m(l0VarF.f304574i);
            String strM3 = com.tencent.mm.wallet_core.ui.r1.m(orders.N.f304549d);
            str2 = l0VarF.f304577o;
            str = strM3;
            strM = strM2;
            string = null;
        }
        if (l0VarF == null || l0VarF.f304576n == 0) {
            str3 = null;
        } else {
            str3 = l0VarF.f304578p;
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                str3 = "," + str3;
            }
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str2) || !com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
            if (!com.tencent.mm.sdk.platformtools.x8.K0(string)) {
                str4 = "," + string;
            }
            string = str4;
        }
        n8Var2.s(strM, d16);
        n8Var2.getClass();
        if (TextUtils.isEmpty(str)) {
            n8Var2.f170494n.setVisibility(8);
        } else {
            n8Var2.f170494n.setVisibility(0);
            n8Var2.f170494n.setText(str);
        }
        n8Var2.q(str2, string);
        String str5 = orders.f169649m;
        n8Var2.getClass();
        if (com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
            n8Var2.A.setVisibility(8);
        } else {
            n8Var2.A.setText(str3);
            n8Var2.A.setVisibility(0);
        }
    }
}
