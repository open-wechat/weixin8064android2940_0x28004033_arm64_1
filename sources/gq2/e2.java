package gq2;

import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;

/* loaded from: classes10.dex */
public final class e2 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ i2 f255381d;

    public e2(i2 i2Var) {
        this.f255381d = i2Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) throws Resources.NotFoundException {
        y1 y1Var = (y1) obj;
        m2.j("MicroMsg.WalletOpenTouchPayUIC", "on receive state: " + y1Var, null);
        boolean z16 = y1Var instanceof x1;
        i2 i2Var = this.f255381d;
        if (z16) {
            AppCompatActivity activity = i2Var.getActivity();
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.wallet_core.ui.WalletBaseUI");
            ((WalletBaseUI) activity).showLoading(false);
            return;
        }
        if (y1Var instanceof u1) {
            AppCompatActivity activity2 = i2Var.getActivity();
            kotlin.jvm.internal.o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.wallet_core.ui.WalletBaseUI");
            ((WalletBaseUI) activity2).hideLoading();
            return;
        }
        if (y1Var instanceof v1) {
            String string = ((v1) y1Var).f255442a;
            if (x8.K0(string)) {
                string = i2Var.getString(R.string.f_k);
            }
            tw4.e1.D(i2Var.getActivity(), string, "", i2Var.getString(R.string.kmf), false, new b2(i2Var));
            return;
        }
        if (y1Var instanceof w1) {
            w1 w1Var = (w1) y1Var;
            String string2 = w1Var.f255447b;
            if (x8.K0(string2)) {
                string2 = i2Var.getString(R.string.f_k);
            }
            tw4.e1.B(i2Var.getActivity(), string2, w1Var.f255446a, i2Var.getString(R.string.l14), i2Var.getString(R.string.kmf), false, new c2(i2Var), new d2(i2Var));
        }
    }
}
