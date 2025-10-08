package ef4;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinEncashView;
import com.tencent.mm.ui.oj;
import java.lang.ref.WeakReference;
import wq4.jg0;
import wq4.jy6;
import wq4.kd;
import wq4.yf5;

/* loaded from: classes10.dex */
public final class u0 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeCoinEncashView f221102d;

    public u0(WeCoinEncashView weCoinEncashView) {
        this.f221102d = weCoinEncashView;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        jy6 jy6Var;
        df4.a aVar = (df4.a) obj;
        WeakReference weakReference = WeCoinEncashView.f169132w;
        WeCoinEncashView weCoinEncashView = this.f221102d;
        weCoinEncashView.getClass();
        if ((aVar != null ? aVar.f210941d : null) != null) {
            yf5 yf5Var = aVar.f210941d;
            boolean z16 = yf5Var instanceof jg0;
            if (z16) {
                kd kdVar = yf5Var.BaseResponse;
                if ((kdVar != null && kdVar.f403044d == 10006) && (jy6Var = ((jg0) yf5Var).f402352e) != null) {
                    com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(weCoinEncashView, 1, 0);
                    String cancel_button_wording = weCoinEncashView.getString(R.string.l9a);
                    kotlin.jvm.internal.o.f(cancel_button_wording, "getString(...)");
                    String confirm_button_wording = weCoinEncashView.getString(R.string.l8s);
                    kotlin.jvm.internal.o.f(confirm_button_wording, "getString(...)");
                    String str = jy6Var.f402754i;
                    if (str != null && str.length() > 0) {
                        cancel_button_wording = jy6Var.f402754i;
                        kotlin.jvm.internal.o.f(cancel_button_wording, "cancel_button_wording");
                    }
                    String str2 = jy6Var.f402753h;
                    if (str2 != null && str2.length() > 0) {
                        confirm_button_wording = jy6Var.f402753h;
                        kotlin.jvm.internal.o.f(confirm_button_wording, "confirm_button_wording");
                    }
                    o3Var.m(cancel_button_wording, confirm_button_wording);
                    h1 h1Var = new h1(o3Var, weCoinEncashView, jy6Var);
                    i1 i1Var = new i1(o3Var, weCoinEncashView, jy6Var);
                    o3Var.D = h1Var;
                    o3Var.E = i1Var;
                    View viewInflate = View.inflate(weCoinEncashView, R.layout.d9g, null);
                    ((ImageView) viewInflate.findViewById(R.id.bys)).setOnClickListener(new j1(o3Var));
                    TextView textView = (TextView) viewInflate.findViewById(R.id.obc);
                    String str3 = jy6Var.f402749d;
                    if (str3 != null) {
                        textView.setText(str3);
                        oj.p0(textView.getPaint());
                    }
                    TextView textView2 = (TextView) viewInflate.findViewById(R.id.f40666cu2);
                    String str4 = jy6Var.f402750e;
                    if (str4 != null) {
                        textView2.setText(str4);
                        com.tencent.mm.wallet_core.ui.r1.y0(textView2, str4, 0, str4.length(), new com.tencent.mm.wallet_core.ui.a0((com.tencent.mm.wallet_core.ui.z) new k1(jy6Var, weCoinEncashView), true), weCoinEncashView);
                    }
                    o3Var.j(viewInflate);
                    o3Var.A();
                    return;
                }
            }
            if (z16) {
                kd kdVar2 = yf5Var.BaseResponse;
                if (kdVar2 != null && kdVar2.f403044d == 10008) {
                    return;
                }
            }
        }
        AppCompatActivity context = weCoinEncashView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ff4.h.e(context, aVar, null);
    }
}
