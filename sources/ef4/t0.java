package ef4;

import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinEncashView;
import wq4.iy6;

/* loaded from: classes8.dex */
public final class t0 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeCoinEncashView f221097d;

    public t0(WeCoinEncashView weCoinEncashView) {
        this.f221097d = weCoinEncashView;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        iy6 iy6Var = (iy6) obj;
        WeCoinEncashView weCoinEncashView = this.f221097d;
        if (iy6Var == null) {
            ViewGroup viewGroup = weCoinEncashView.f169143r;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
                return;
            } else {
                kotlin.jvm.internal.o.o("cutTaxEntrace");
                throw null;
            }
        }
        ViewGroup viewGroup2 = weCoinEncashView.f169143r;
        if (viewGroup2 == null) {
            kotlin.jvm.internal.o.o("cutTaxEntrace");
            throw null;
        }
        viewGroup2.setVisibility(0);
        TextView textView = weCoinEncashView.f169144s;
        if (textView == null) {
            kotlin.jvm.internal.o.o("cutTaxTitle");
            throw null;
        }
        textView.setText(iy6Var.f401978d);
        TextView textView2 = weCoinEncashView.f169145t;
        if (textView2 != null) {
            textView2.setText(iy6Var.f401979e);
        } else {
            kotlin.jvm.internal.o.o("cutTaxDesc");
            throw null;
        }
    }
}
