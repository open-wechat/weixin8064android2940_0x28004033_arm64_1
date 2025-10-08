package bh3;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class b1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ g1 f15944d;

    public b1(g1 g1Var) {
        this.f15944d = g1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        g1 g1Var = this.f15944d;
        if (x8.K0(g1Var.f())) {
            g1Var.g(false, null);
            g1Var.h();
        } else {
            Context context = g1Var.f15993d;
            g1Var.f15999m = tw4.e1.P(context, "", context.getString(R.string.zq), false, false, null);
            rg0.j1.d().g(new xg3.g0());
        }
    }
}
