package iv3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.view.MMPAGView;
import kotlin.Result;

/* loaded from: classes3.dex */
public final class s3 implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMPAGView f273004d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f273005e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d4 f273006f;

    public s3(MMPAGView mMPAGView, kotlinx.coroutines.q qVar, d4 d4Var) {
        this.f273004d = mMPAGView;
        this.f273005e = qVar;
        this.f273006f = d4Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        d4 d4Var = this.f273006f;
        SnsMethodCalculate.markStartTimeMs("onDismiss", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$startFullScreenPag$4$1$2");
        MMPAGView mMPAGView = this.f273004d;
        mMPAGView.n();
        mMPAGView.setVisibility(8);
        try {
            kotlinx.coroutines.q qVar = this.f273005e;
            Result.Companion companion = Result.INSTANCE;
            ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(oh5.f0.f319900a));
        } catch (IllegalStateException e16) {
            com.tencent.mm.sdk.platformtools.m2.n(d4Var.j(), e16, "onDismissListener resume error!", new Object[0]);
        }
        r1 r1Var = d4.V;
        SnsMethodCalculate.markStartTimeMs("access$startAnim", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        d4Var.c0();
        SnsMethodCalculate.markEndTimeMs("access$startAnim", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        SnsMethodCalculate.markEndTimeMs("onDismiss", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$startFullScreenPag$4$1$2");
    }
}
