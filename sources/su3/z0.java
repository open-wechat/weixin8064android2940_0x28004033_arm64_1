package su3;

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.q84;

/* loaded from: classes4.dex */
public class z0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f359238d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CardLayoutManager f359239e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f359240f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ uq3.u0 f359241g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f359242h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ b1 f359243i;

    public z0(b1 b1Var, y0 y0Var, CardLayoutManager cardLayoutManager, SnsInfo snsInfo, uq3.u0 u0Var, boolean z16) {
        this.f359243i = b1Var;
        this.f359238d = y0Var;
        this.f359239e = cardLayoutManager;
        this.f359240f = snsInfo;
        this.f359241g = u0Var;
        this.f359242h = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        FrameLayout frameLayout;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper$1");
        SnsMethodCalculate.markStartTimeMs("access$002", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper");
        this.f359243i.f359068j = true;
        SnsMethodCalculate.markEndTimeMs("access$002", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper");
        y0 y0Var = this.f359238d;
        if (y0Var != null && (frameLayout = y0Var.f359215h) != null) {
            Context context = frameLayout.getContext();
            if (!(context instanceof Activity) || ((Activity) context).isFinishing()) {
                m2.s("SnsAd.SlideFullCardVideoPlayHelper", "doPlayVideo, but activity is finishing", null);
            } else {
                b1 b1Var = this.f359243i;
                CardLayoutManager cardLayoutManager = this.f359239e;
                FrameLayout frameLayout2 = y0Var.f359215h;
                SnsInfo snsInfo = this.f359240f;
                q84 q84Var = this.f359241g.f375038e;
                boolean z16 = this.f359242h;
                SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper");
                b1Var.i(cardLayoutManager, frameLayout2, snsInfo, q84Var, z16);
                SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper");
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper$1");
    }
}
