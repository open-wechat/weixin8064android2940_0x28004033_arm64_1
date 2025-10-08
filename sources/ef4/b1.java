package ef4;

import android.view.View;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinEncashView;
import java.util.ArrayList;
import wq4.iy6;

/* loaded from: classes10.dex */
public final class b1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeCoinEncashView f220900d;

    public b1(WeCoinEncashView weCoinEncashView) {
        this.f220900d = weCoinEncashView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinEncashView$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WeCoinEncashView weCoinEncashView = this.f220900d;
        df4.n nVar = weCoinEncashView.f169138m;
        if (nVar == null) {
            kotlin.jvm.internal.o.o("mViewModel");
            throw null;
        }
        iy6 iy6Var = (iy6) nVar.f211024u.getValue();
        if (iy6Var != null && (str = iy6Var.f401980f) != null) {
            com.tencent.mm.wallet_core.ui.r1.Z(weCoinEncashView, str, false, 1001);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinEncashView$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
