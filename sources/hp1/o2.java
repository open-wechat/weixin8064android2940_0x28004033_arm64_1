package hp1;

import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;
import wq4.i84;

/* loaded from: classes10.dex */
public final class o2 implements com.tencent.mm.ui.widget.picker.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.picker.b0 f264028a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ep1.a3 f264029b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ep1.b3 f264030c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q2 f264031d;

    public o2(com.tencent.mm.ui.widget.picker.b0 b0Var, ep1.a3 a3Var, ep1.b3 b3Var, q2 q2Var) {
        this.f264028a = b0Var;
        this.f264029b = a3Var;
        this.f264030c = b3Var;
        this.f264031d = q2Var;
    }

    @Override // com.tencent.mm.ui.widget.picker.z
    public final void onResult(boolean z16, Object obj, Object obj2) {
        com.tencent.mm.ui.widget.picker.b0 b0Var = this.f264028a;
        b0Var.d();
        if (z16) {
            ep1.a3 a3Var = this.f264029b;
            if (a3Var.T != ((i84) a3Var.U.get(b0Var.b())).f401407d) {
                TextView textView = this.f264030c.f222701o;
                kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.String");
                textView.setText((String) obj);
                a3Var.T = ((i84) a3Var.U.get(b0Var.b())).f401407d;
                q2 q2Var = this.f264031d;
                AppCompatActivity activity = q2Var.getActivity();
                kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI");
                ((WalletCollectQrCodeUI) activity).v7(a3Var);
                AppCompatActivity activity2 = q2Var.getActivity();
                kotlin.jvm.internal.o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI");
                ((WalletCollectQrCodeUI) activity2).Z6();
                AppCompatActivity activity3 = q2Var.getActivity();
                kotlin.jvm.internal.o.e(activity3, "null cannot be cast to non-null type com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI");
                ((WalletCollectQrCodeUI) activity3).Y6(2, true);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(25983, 19, 2, Long.valueOf(a3Var.T));
            }
        }
    }
}
