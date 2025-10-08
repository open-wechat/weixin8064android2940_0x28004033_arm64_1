package ef4;

import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinEncashView;
import wq4.fy4;
import wq4.mz6;

/* loaded from: classes10.dex */
public final class y0 implements df4.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WeCoinEncashView f221122a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ mz6 f221123b;

    public y0(WeCoinEncashView weCoinEncashView, mz6 mz6Var) {
        this.f221122a = weCoinEncashView;
        this.f221123b = mz6Var;
    }

    @Override // df4.b
    public void a(fy4 fy4Var) {
        if (fy4Var == null || fy4Var.f399496e != 3) {
            return;
        }
        this.f221122a.N6(this.f221123b);
    }
}
