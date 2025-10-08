package hp1;

import android.view.View;
import com.tencent.mm.plugin.collect.ui.CollectHKMainUI;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class m0 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ ep1.t1 f264007d;

    /* renamed from: e */
    public final /* synthetic */ CollectHKMainUI f264008e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(CollectHKMainUI collectHKMainUI, ep1.t1 t1Var) {
        super(false);
        this.f264008e = collectHKMainUI;
        this.f264007d = t1Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        ep1.t1 t1Var = this.f264007d;
        if (x8.K0(t1Var.f222855u)) {
            return;
        }
        com.tencent.mm.wallet_core.ui.r1.Y(this.f264008e.getContext(), t1Var.f222855u, true);
    }
}
