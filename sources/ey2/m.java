package ey2;

import android.view.View;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPayCardManagerUI;
import com.tencent.mm.wallet_core.ui.z1;
import wq4.df4;

/* loaded from: classes4.dex */
public class m extends z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ df4 f224556d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ HoneyPayCardManagerUI f224557e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(HoneyPayCardManagerUI honeyPayCardManagerUI, df4 df4Var) {
        super(false);
        this.f224557e = honeyPayCardManagerUI;
        this.f224556d = df4Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        com.tencent.mm.wallet_core.ui.r1.Y(this.f224557e.getContext(), this.f224556d.f397347e, false);
    }
}
