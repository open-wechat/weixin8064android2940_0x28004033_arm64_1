package xf4;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public final class z0 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ k1 f423203d;

    /* renamed from: e */
    public final /* synthetic */ a1 f423204e;

    /* renamed from: f */
    public final /* synthetic */ int f423205f;

    /* renamed from: g */
    public final /* synthetic */ u0 f423206g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(k1 k1Var, a1 a1Var, int i16, u0 u0Var) {
        super(false);
        this.f423203d = k1Var;
        this.f423204e = a1Var;
        this.f423205f = i16;
        this.f423206g = u0Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        int i16 = this.f423203d.f423085a;
        a1 a1Var = this.f423204e;
        if (i16 > a1Var.f423015o) {
            return;
        }
        int i17 = a1Var.f423009f;
        u0 u0Var = this.f423206g;
        if (i17 <= 0) {
            a1Var.f423009f = i16;
            a1Var.notifyItemChanged(this.f423205f);
            u0Var.f423182e.announceForAccessibility(a1Var.f423007d.getString(R.string.m2f, u0Var.f423183f.getText()));
        } else if (a1Var.f423010g <= 0) {
            if (i17 > i16) {
                a1Var.f423010g = i17;
                a1Var.f423009f = i16;
                String string = a1Var.f423007d.getString(R.string.m2f, String.valueOf(i16 % 100));
                kotlin.jvm.internal.o.f(string, "getString(...)");
                u0Var.f423182e.announceForAccessibility(string + ", " + a1Var.f423007d.getString(R.string.m2e, String.valueOf(a1Var.f423010g % 100)));
            } else {
                a1Var.f423010g = i16;
                u0Var.f423182e.announceForAccessibility(a1Var.f423007d.getString(R.string.m2e, u0Var.f423183f.getText()));
            }
            a1Var.notifyDataSetChanged();
        } else {
            a1Var.f423009f = i16;
            a1Var.f423010g = 0;
            a1Var.notifyDataSetChanged();
            u0Var.f423182e.announceForAccessibility(a1Var.f423007d.getString(R.string.m2f, u0Var.f423183f.getText()));
        }
        w0 w0Var = a1Var.f423016p;
        if (w0Var != null) {
            int i18 = a1Var.f423009f;
            int i19 = a1Var.f423010g;
            m2.j("MicroMsg.WalletComplexDatePicker", "onSelected start:" + i18 + " end:" + i19, null);
            s0 s0Var = ((p0) w0Var).f423116a;
            s0Var.P = i18;
            s0Var.Q = i19;
            s0Var.o();
            s0Var.f();
        }
    }
}
