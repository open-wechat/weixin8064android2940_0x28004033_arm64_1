package ey2;

import android.view.View;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPayMainUI;
import com.tencent.mm.wallet_core.ui.z1;

/* loaded from: classes4.dex */
public class s0 extends z1 {

    /* renamed from: d */
    public final /* synthetic */ HoneyPayMainUI f224580d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(HoneyPayMainUI honeyPayMainUI) {
        super(false);
        this.f224580d = honeyPayMainUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        HoneyPayMainUI honeyPayMainUI = this.f224580d;
        String str = honeyPayMainUI.f133794e;
        HoneyPayMainUI.M6(honeyPayMainUI);
    }
}
