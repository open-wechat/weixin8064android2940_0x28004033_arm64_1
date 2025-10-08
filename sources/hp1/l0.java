package hp1;

import android.view.View;
import com.tencent.mm.plugin.collect.ui.CollectHKMainUI;

/* loaded from: classes10.dex */
public class l0 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ ep1.t1 f263994d;

    /* renamed from: e */
    public final /* synthetic */ CollectHKMainUI f263995e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(CollectHKMainUI collectHKMainUI, ep1.t1 t1Var) {
        super(false);
        this.f263995e = collectHKMainUI;
        this.f263994d = t1Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        com.tencent.mm.wallet_core.ui.r1.Y(this.f263995e.getContext(), this.f263994d.f222852r, false);
    }
}
