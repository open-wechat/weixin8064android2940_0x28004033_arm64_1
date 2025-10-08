package hp1;

import android.view.View;
import com.tencent.mm.plugin.collect.ui.CollectMainUI;

/* loaded from: classes10.dex */
public class n1 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CollectMainUI f264020d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(CollectMainUI collectMainUI) {
        super(false);
        this.f264020d = collectMainUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        CollectMainUI collectMainUI = this.f264020d;
        collectMainUI.f90973m.z();
        collectMainUI.f90973m = null;
    }
}
