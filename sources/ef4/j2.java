package ef4;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinIncomeDetailView;

/* loaded from: classes6.dex */
public final class j2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeCoinIncomeDetailView f221014d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f221015e;

    public j2(WeCoinIncomeDetailView weCoinIncomeDetailView, String str) {
        this.f221014d = weCoinIncomeDetailView;
        this.f221015e = str;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        WeCoinIncomeDetailView weCoinIncomeDetailView = this.f221014d;
        df4.s sVar = weCoinIncomeDetailView.f169160t;
        if (sVar == null) {
            kotlin.jvm.internal.o.o("mViewModel");
            throw null;
        }
        sVar.D3(3);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", this.f221015e);
        intent.putExtra("showShare", false);
        intent.putExtra(com.tencent.mm.ui.x2.f199149r, true);
        com.tencent.mm.wallet_core.ui.r1.W(weCoinIncomeDetailView.getContext(), intent);
        return true;
    }
}
