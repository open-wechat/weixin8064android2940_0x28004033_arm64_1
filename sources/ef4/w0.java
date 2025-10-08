package ef4;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinEncashView;
import java.lang.ref.WeakReference;
import java.util.Objects;
import wq4.bq3;
import wq4.vz4;

/* loaded from: classes10.dex */
public final class w0 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeCoinEncashView f221112d;

    public w0(WeCoinEncashView weCoinEncashView) {
        this.f221112d = weCoinEncashView;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        bq3 bq3Var;
        vz4 vz4Var = (vz4) obj;
        WeakReference weakReference = WeCoinEncashView.f169132w;
        WeCoinEncashView weCoinEncashView = this.f221112d;
        weCoinEncashView.getClass();
        Objects.toString(vz4Var);
        if (vz4Var == null || (bq3Var = vz4Var.f413004f) == null) {
            return;
        }
        y0 y0Var = new y0(weCoinEncashView, vz4Var.f413003e);
        AppCompatActivity context = weCoinEncashView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ff4.h.f(context, bq3Var, y0Var);
    }
}
