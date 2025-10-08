package hp1;

import android.view.View;
import com.tencent.mm.plugin.collect.ui.CollectMainUI;
import com.tencent.mm.plugin.wallet_core.ui.c7;

/* loaded from: classes10.dex */
public class a2 implements c7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CollectMainUI f263860a;

    public a2(CollectMainUI collectMainUI) {
        this.f263860a = collectMainUI;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.c7
    public void a(View view) {
        int i16 = CollectMainUI.Y1;
        CollectMainUI collectMainUI = this.f263860a;
        if (collectMainUI.f90997y0 == 8) {
            collectMainUI.T6(null, null);
            collectMainUI.V6(2);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13944, 5);
            return;
        }
        boolean z16 = collectMainUI.N1;
        if (!z16) {
            collectMainUI.U6();
        } else if (z16) {
            new ep1.h(collectMainUI.G1).j().s(new v1(collectMainUI));
        } else {
            collectMainUI.U6();
        }
    }
}
