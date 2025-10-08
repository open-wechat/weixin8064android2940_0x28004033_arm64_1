package hp1;

import android.view.View;
import com.tencent.mm.plugin.collect.ui.CollectMainUI;
import com.tencent.mm.plugin.wallet_core.ui.c7;

/* loaded from: classes10.dex */
public class c2 implements c7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CollectMainUI f263880a;

    public c2(CollectMainUI collectMainUI) {
        this.f263880a = collectMainUI;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.c7
    public void a(View view) {
        CollectMainUI collectMainUI = this.f263880a;
        collectMainUI.W = false;
        collectMainUI.f7();
        collectMainUI.H.setText(collectMainUI.f90977p0);
        collectMainUI.h7();
    }
}
