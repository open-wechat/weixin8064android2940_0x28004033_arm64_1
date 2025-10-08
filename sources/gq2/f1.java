package gq2;

import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;

/* loaded from: classes10.dex */
public final class f1 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ j1 f255384d;

    public f1(j1 j1Var) {
        this.f255384d = j1Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) throws Resources.NotFoundException {
        y0 y0Var = (y0) obj;
        m2.j("MicroMsg.WalletOpenTouchPayAfterPayFinishUIC", "on receive state: " + y0Var, null);
        boolean z16 = y0Var instanceof x0;
        j1 j1Var = this.f255384d;
        if (z16) {
            AppCompatActivity activity = j1Var.getActivity();
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.wallet_core.ui.WalletBaseUI");
            ((WalletBaseUI) activity).showLoading(false);
            return;
        }
        if (y0Var instanceof u0) {
            AppCompatActivity activity2 = j1Var.getActivity();
            kotlin.jvm.internal.o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.wallet_core.ui.WalletBaseUI");
            ((WalletBaseUI) activity2).hideLoading();
            return;
        }
        if (y0Var instanceof v0) {
            String string = ((v0) y0Var).f255441a;
            if (x8.K0(string)) {
                string = j1Var.getString(R.string.f_k);
            }
            tw4.e1.D(j1Var.getActivity(), string, "", j1Var.getString(R.string.kmf), false, new c1(j1Var));
            return;
        }
        if (y0Var instanceof w0) {
            w0 w0Var = (w0) y0Var;
            String string2 = w0Var.f255445b;
            if (x8.K0(string2)) {
                string2 = j1Var.getString(R.string.f_k);
            }
            tw4.e1.B(j1Var.getActivity(), string2, w0Var.f255444a, j1Var.getString(R.string.l14), j1Var.getString(R.string.kmf), false, new d1(j1Var), new e1(j1Var));
        }
    }
}
