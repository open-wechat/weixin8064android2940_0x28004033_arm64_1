package wf4;

import android.view.View;
import com.tencent.mm.wallet_core.ui.z1;

/* loaded from: classes10.dex */
public final class p1 extends z1 {

    /* renamed from: d */
    public final /* synthetic */ u1 f391711d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(u1 u1Var) {
        super(false);
        this.f391711d = u1Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        u1 u1Var = this.f391711d;
        u1Var.B(0);
        t1 t1Var = u1Var.R;
        if (t1Var != null) {
            t1Var.a(u1Var.Q);
        }
    }
}
