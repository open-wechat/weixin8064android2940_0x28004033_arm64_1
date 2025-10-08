package hp1;

import android.view.View;
import com.tencent.mm.plugin.collect.ui.CollectMainUI;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class e1 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CollectMainUI f263911d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(CollectMainUI collectMainUI) {
        super(false);
        this.f263911d = collectMainUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        CollectMainUI collectMainUI = this.f263911d;
        if (x8.K0(collectMainUI.f90986t1)) {
            return;
        }
        com.tencent.mm.wallet_core.ui.r1.Y(com.tencent.mm.sdk.platformtools.a3.f181960a, collectMainUI.f90986t1, true);
    }
}
