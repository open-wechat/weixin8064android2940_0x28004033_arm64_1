package gq2;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import tw4.u7;

/* loaded from: classes10.dex */
public final class a2 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ i2 f255363d;

    public a2(i2 i2Var) {
        this.f255363d = i2Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        t1 t1Var = (t1) obj;
        m2.j("MicroMsg.WalletOpenTouchPayUIC", "on receive event: " + t1Var, null);
        boolean z16 = t1Var instanceof n1;
        i2 i2Var = this.f255363d;
        if (z16) {
            Bundle bundleE = com.tencent.mm.wallet_core.a.e(i2Var.getActivity());
            if (bundleE == null) {
                m2.e("MicroMsg.WalletOpenTouchPayUIC", "contextdata is null,for that reason program can't get user pwd", null);
                i14.n.g(1000, -1000223, -1, "contextdata is null,for that reason program can't get user pwd");
                i2Var.B3(new v1(i2Var.getString(R.string.f_k)));
                return;
            }
            String string = bundleE.getString("pwd");
            if (TextUtils.isEmpty(string)) {
                m2.e("MicroMsg.WalletOpenTouchPayUIC", "get user pwd error", null);
                i14.n.g(1000, -1000223, -1, "get user pwd error");
                i2Var.B3(new v1(i2Var.getString(R.string.f_k)));
                return;
            }
            dq2.o oVar = (dq2.o) rg0.j1.s(dq2.o.class);
            if (!oVar.T4()) {
                i2Var.B3(new v1(i2Var.getString(R.string.kut)));
                return;
            } else {
                if (!oVar.H7()) {
                    m2.e("MicroMsg.WalletOpenTouchPayUIC", "device is not support FingerPrintAuth", null);
                    return;
                }
                qd5.m.c().b();
                kotlin.jvm.internal.o.d(string);
                i2Var.C3(new r1(string));
                return;
            }
        }
        if (t1Var instanceof r1) {
            i2Var.B3(x1.f255450a);
            String str = ((r1) t1Var).f255431a;
            ((dq2.o) rg0.j1.s(dq2.o.class)).P0(new Object[0]);
            i2Var.f255398d = str;
            m2.j("MicroMsg.WalletOpenTouchPayUIC", "hy: start gen auth key", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1104, 35);
            Object value = ((oh5.n) i2Var.f255399e).getValue();
            kotlin.jvm.internal.o.f(value, "getValue(...)");
            g2 g2Var = new g2(i2Var);
            ((z00.i) ((z00.k) bv4.n0.c(z00.k.class))).getClass();
            ((e14.m) ((z00.q) value)).b(g2Var, true, 1, new eq2.c(str, 1), 0);
            return;
        }
        if (t1Var instanceof m1) {
            AppCompatActivity activity = i2Var.getActivity();
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.wallet_core.ui.WalletBaseUI");
            ((z00.i) ((z00.k) bv4.n0.c(z00.k.class))).getClass();
            ((WalletBaseUI) activity).doSceneProgress(new eq2.a(1), false);
            return;
        }
        if (t1Var instanceof s1) {
            i2Var.B3(u1.f255438a);
            String str2 = ((s1) t1Var).f255434a;
            m2.j("MicroMsg.WalletOpenTouchPayUIC", "request authentication", null);
            if (x8.K0(str2)) {
                m2.s("MicroMsg.WalletOpenTouchPayUIC", "no challenge!!", null);
                return;
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1104, 41);
            dq2.o oVar2 = (dq2.o) rg0.j1.s(dq2.o.class);
            dq2.f fVar = new dq2.f(str2, 1);
            fVar.f215478d = a3.j(R.string.heh);
            fVar.f215479e = a3.j(R.string.heg);
            fVar.f215480f = a3.j(R.string.sg);
            oVar2.k8(i2Var.getContext(), fVar, new h2(i2Var));
            return;
        }
        if (t1Var instanceof o1) {
            AppCompatActivity activity2 = i2Var.getActivity();
            kotlin.jvm.internal.o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.wallet_core.ui.WalletBaseUI");
            z00.k kVar = (z00.k) bv4.n0.c(z00.k.class);
            o1 o1Var = (o1) t1Var;
            String str3 = o1Var.f255421a;
            String str4 = i2Var.f255398d;
            ((z00.i) kVar).getClass();
            ((WalletBaseUI) activity2).doSceneProgress(new eq2.b(str3, o1Var.f255422b, str4, 1), true);
            return;
        }
        if (t1Var instanceof l1) {
            AppCompatActivity activity3 = i2Var.getActivity();
            kotlin.jvm.internal.o.e(activity3, "null cannot be cast to non-null type com.tencent.mm.wallet_core.ui.WalletBaseUI");
            ((WalletBaseUI) activity3).doSceneProgress(new jf4.e0(null, 19), true);
        } else if (t1Var instanceof p1) {
            com.tencent.mm.wallet_core.a.c(i2Var.getActivity(), new Bundle(), 0);
            u7.makeText(a3.f181960a, R.string.f_l, 0).show();
        } else if (t1Var instanceof q1) {
            com.tencent.mm.wallet_core.a.c(i2Var.getActivity(), new Bundle(), ((q1) t1Var).f255428a);
        }
    }
}
