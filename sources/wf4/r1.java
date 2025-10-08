package wf4;

import android.view.View;
import com.tencent.mm.wallet_core.ui.z1;

/* loaded from: classes10.dex */
public final class r1 extends z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u1 f391728d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(u1 u1Var) {
        super(false);
        this.f391728d = u1Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        u1 u1Var = this.f391728d;
        u1Var.B(201);
        t1 t1Var = u1Var.R;
        if (t1Var != null) {
            t1Var.a(u1Var.Q);
        }
    }
}
