package gq2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;

/* loaded from: classes10.dex */
public final class b1 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ j1 f255368d;

    public b1(j1 j1Var) {
        this.f255368d = j1Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        t0 t0Var = (t0) obj;
        m2.j("MicroMsg.WalletOpenTouchPayAfterPayFinishUIC", "on receive event: " + t0Var, null);
        boolean z16 = t0Var instanceof n0;
        j1 j1Var = this.f255368d;
        if (z16) {
            String stringExtra = j1Var.getIntent().getStringExtra("kindaPayPwd");
            if (stringExtra == null || stringExtra.length() == 0) {
                m2.s("MicroMsg.WalletOpenTouchPayAfterPayFinishUIC", "password is null", null);
                j1Var.getActivity().finish();
                return;
            }
            dq2.o oVar = (dq2.o) rg0.j1.s(dq2.o.class);
            if (!oVar.T4()) {
                m2.s("MicroMsg.WalletOpenTouchPayAfterPayFinishUIC", "not enrolled fingerprint", null);
                j1Var.getActivity().finish();
                return;
            } else if (cq2.m0.a()) {
                m2.s("MicroMsg.WalletOpenTouchPayAfterPayFinishUIC", "has opened touch pay", null);
                j1Var.getActivity().finish();
                return;
            } else if (oVar.H7()) {
                qd5.m.c().b();
                j1Var.C3(new r0(stringExtra));
                return;
            } else {
                m2.s("MicroMsg.WalletOpenTouchPayAfterPayFinishUIC", "can't use soter", null);
                j1Var.getActivity().finish();
                return;
            }
        }
        if (t0Var instanceof r0) {
            j1Var.B3(x0.f255449a);
            String str = ((r0) t0Var).f255430a;
            ((dq2.o) rg0.j1.s(dq2.o.class)).P0(new Object[0]);
            j1Var.f255403d = str;
            m2.j("MicroMsg.WalletOpenTouchPayAfterPayFinishUIC", "hy: start gen auth key", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1104, 35);
            Object value = ((oh5.n) j1Var.f255404e).getValue();
            kotlin.jvm.internal.o.f(value, "getValue(...)");
            h1 h1Var = new h1(j1Var);
            ((z00.i) ((z00.k) bv4.n0.c(z00.k.class))).getClass();
            ((e14.m) ((z00.q) value)).b(h1Var, true, 1, new eq2.c(str, 1), 0);
            return;
        }
        if (t0Var instanceof m0) {
            AppCompatActivity activity = j1Var.getActivity();
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.wallet_core.ui.WalletBaseUI");
            ((z00.i) ((z00.k) bv4.n0.c(z00.k.class))).getClass();
            ((WalletBaseUI) activity).doSceneProgress(new eq2.a(1), false);
            return;
        }
        if (t0Var instanceof s0) {
            j1Var.B3(u0.f255437a);
            String str2 = ((s0) t0Var).f255433a;
            m2.j("MicroMsg.WalletOpenTouchPayAfterPayFinishUIC", "request authentication", null);
            if (x8.K0(str2)) {
                m2.s("MicroMsg.WalletOpenTouchPayAfterPayFinishUIC", "no challenge!!", null);
                return;
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1104, 41);
            dq2.o oVar2 = (dq2.o) rg0.j1.s(dq2.o.class);
            dq2.f fVar = new dq2.f(str2, 1);
            fVar.f215478d = a3.j(R.string.heh);
            fVar.f215479e = a3.j(R.string.heg);
            fVar.f215480f = a3.j(R.string.sg);
            oVar2.k8(j1Var.getContext(), fVar, new i1(j1Var));
            return;
        }
        if (t0Var instanceof o0) {
            AppCompatActivity activity2 = j1Var.getActivity();
            kotlin.jvm.internal.o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.wallet_core.ui.WalletBaseUI");
            z00.k kVar = (z00.k) bv4.n0.c(z00.k.class);
            o0 o0Var = (o0) t0Var;
            String str3 = o0Var.f255419a;
            String str4 = j1Var.f255403d;
            ((z00.i) kVar).getClass();
            ((WalletBaseUI) activity2).doSceneProgress(new eq2.b(str3, o0Var.f255420b, str4, 1), true);
            return;
        }
        if (t0Var instanceof l0) {
            AppCompatActivity activity3 = j1Var.getActivity();
            kotlin.jvm.internal.o.e(activity3, "null cannot be cast to non-null type com.tencent.mm.wallet_core.ui.WalletBaseUI");
            ((WalletBaseUI) activity3).doSceneProgress(new jf4.e0(null, 19), true);
        } else if (t0Var instanceof p0) {
            tw4.e1.D(j1Var.getActivity(), j1Var.getString(R.string.f_m), j1Var.getString(R.string.f_j), j1Var.getString(R.string.kuq), false, new a1(j1Var));
        } else if (t0Var instanceof q0) {
            j1Var.getActivity().finish();
        }
    }
}
