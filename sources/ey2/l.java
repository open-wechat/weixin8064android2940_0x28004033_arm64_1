package ey2;

import android.view.View;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPayCardManagerUI;
import com.tencent.mm.wallet_core.ui.z1;

/* loaded from: classes4.dex */
public class l extends z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HoneyPayCardManagerUI f224553d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(HoneyPayCardManagerUI honeyPayCardManagerUI) {
        super(false);
        this.f224553d = honeyPayCardManagerUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        this.f224553d.finish();
    }
}
