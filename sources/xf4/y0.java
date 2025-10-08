package xf4;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public final class y0 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ a1 f423197d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(a1 a1Var) {
        super(false);
        this.f423197d = a1Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) throws Resources.NotFoundException {
        w0 w0Var = this.f423197d.f423016p;
        if (w0Var != null) {
            m2.j("MicroMsg.WalletComplexDatePicker", "onClickSelectMonth", null);
            s0.d(((p0) w0Var).f423116a);
        }
    }
}
