package ey2;

import android.view.View;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPayMainUI;
import wq4.in3;

/* loaded from: classes4.dex */
public class q0 implements com.tencent.mm.wallet_core.ui.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in3 f224570a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HoneyPayMainUI f224571b;

    public q0(HoneyPayMainUI honeyPayMainUI, in3 in3Var) {
        this.f224571b = honeyPayMainUI;
        this.f224570a = in3Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z
    public void onClick(View view) {
        com.tencent.mm.wallet_core.ui.r1.Y(this.f224571b, this.f224570a.f401753p.f400096f, true);
    }
}
