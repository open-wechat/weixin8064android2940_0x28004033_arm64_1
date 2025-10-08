package ef4;

import android.view.MenuItem;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinRechargeView;

/* loaded from: classes6.dex */
public final class k3 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeCoinRechargeView f221023d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f221024e;

    public k3(WeCoinRechargeView weCoinRechargeView, di5.a aVar) {
        this.f221023d = weCoinRechargeView;
        this.f221024e = aVar;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        df4.n0 n0Var = this.f221023d.f169168e;
        if (n0Var == null) {
            kotlin.jvm.internal.o.o("mViewModel");
            throw null;
        }
        n0Var.B3(1);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(21658, 1);
        this.f221024e.invoke();
        return true;
    }
}
