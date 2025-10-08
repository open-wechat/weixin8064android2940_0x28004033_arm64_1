package sy3;

import android.content.Intent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f359640d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f359641e;

    public z(d0 d0Var, boolean z16) {
        this.f359640d = d0Var;
        this.f359641e = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoAniUIC$runExitAni$1$1$onAnimationEnd$1");
        SnsMethodCalculate.markStartTimeMs("access$isPreview$p", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoAniUIC");
        d0 d0Var = this.f359640d;
        boolean z16 = d0Var.f359577p;
        SnsMethodCalculate.markEndTimeMs("access$isPreview$p", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoAniUIC");
        if (z16) {
            Intent intent = new Intent();
            intent.putExtra("sns_update_preview_video_del", this.f359641e);
            d0Var.getActivity().setResult(-1, intent);
        }
        d0Var.getActivity().finish();
        d0Var.getActivity().overridePendingTransition(0, 0);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoAniUIC$runExitAni$1$1$onAnimationEnd$1");
    }
}
