package iv3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes4.dex */
public final class w5 implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ c6 f273078d;

    /* renamed from: e */
    public final /* synthetic */ MMPAGView f273079e;

    public w5(c6 c6Var, MMPAGView mMPAGView) {
        this.f273078d = c6Var;
        this.f273079e = mMPAGView;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        SnsMethodCalculate.markStartTimeMs("onDismiss", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$startFullScreenPag$1");
        String str = this.f273078d.j() + "dialog_dismissCallback";
        MMPAGView mMPAGView = this.f273079e;
        c6 c6Var = this.f273078d;
        try {
            mMPAGView.n();
            mMPAGView.setVisibility(8);
            ((rd5.t0) rd5.t0.f344539d).g(new v5(c6Var, mMPAGView));
            SnsMethodCalculate.markStartTimeMs("access$getMVibrateJob$p", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
            kotlinx.coroutines.q2 q2Var = c6Var.N;
            SnsMethodCalculate.markEndTimeMs("access$getMVibrateJob$p", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
        } catch (Throwable th6) {
            pw3.p.c(str, th6);
        }
        SnsMethodCalculate.markEndTimeMs("onDismiss", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$startFullScreenPag$1");
    }
}
