package vf4;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.z1;

/* loaded from: classes4.dex */
public class i0 extends z1 {

    /* renamed from: d */
    public final /* synthetic */ j0 f381435d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(j0 j0Var) {
        super(false);
        this.f381435d = j0Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        m2.j("MicroMsg.WcPayCashierFetchFavorDialog", "click back", null);
        this.f381435d.cancel();
    }
}
