package ov3;

import android.animation.ValueAnimator;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenRecyclerView;
import com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class f extends Handler {

    /* renamed from: a */
    public final /* synthetic */ AdBulletScreenView f322687a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(AdBulletScreenView adBulletScreenView, Looper looper) {
        super(looper);
        this.f322687a = adBulletScreenView;
    }

    @Override // android.os.Handler
    public void handleMessage(Message msg) {
        uq3.c cVar;
        SnsMethodCalculate.markStartTimeMs("handleMessage", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView$mAnimHandler$1");
        o.g(msg, "msg");
        int i16 = AdBulletScreenView.f153757t;
        SnsMethodCalculate.markStartTimeMs("access$getMBulletScreenInfo$p", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView");
        AdBulletScreenView adBulletScreenView = this.f322687a;
        uq3.c cVar2 = adBulletScreenView.f153758d;
        SnsMethodCalculate.markEndTimeMs("access$getMBulletScreenInfo$p", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView");
        if (cVar2 == null) {
            SnsMethodCalculate.markEndTimeMs("handleMessage", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView$mAnimHandler$1");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("access$doAnim", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView");
        adBulletScreenView.getClass();
        SnsMethodCalculate.markStartTimeMs("doAnim", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView");
        AdBulletScreenRecyclerView adBulletScreenRecyclerView = adBulletScreenView.f153759e;
        if (adBulletScreenRecyclerView == null || (cVar = adBulletScreenView.f153758d) == null) {
            SnsMethodCalculate.markEndTimeMs("doAnim", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView");
        } else {
            int currentScrollY = adBulletScreenRecyclerView.getCurrentScrollY();
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(currentScrollY, adBulletScreenView.f153762h + currentScrollY + adBulletScreenView.f153764m);
            SnsMethodCalculate.markStartTimeMs("getBulletShootingDuration", "com.tencent.mm.plugin.sns.ad.adxml.AdBulletScreenInfo");
            long j16 = cVar.f374860g;
            SnsMethodCalculate.markEndTimeMs("getBulletShootingDuration", "com.tencent.mm.plugin.sns.ad.adxml.AdBulletScreenInfo");
            valueAnimatorOfInt.setDuration(j16);
            valueAnimatorOfInt.addUpdateListener(new e(adBulletScreenRecyclerView));
            valueAnimatorOfInt.start();
            SnsMethodCalculate.markEndTimeMs("doAnim", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView");
        }
        SnsMethodCalculate.markEndTimeMs("access$doAnim", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView");
        SnsMethodCalculate.markStartTimeMs("access$getMIsStopAnim$p", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView");
        boolean z16 = adBulletScreenView.f153760f;
        SnsMethodCalculate.markEndTimeMs("access$getMIsStopAnim$p", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView");
        if (!z16) {
            removeCallbacksAndMessages(null);
            SnsMethodCalculate.markStartTimeMs("getBulletShootingTime", "com.tencent.mm.plugin.sns.ad.adxml.AdBulletScreenInfo");
            long j17 = cVar2.f374861h;
            SnsMethodCalculate.markEndTimeMs("getBulletShootingTime", "com.tencent.mm.plugin.sns.ad.adxml.AdBulletScreenInfo");
            sendEmptyMessageDelayed(1, j17);
        }
        SnsMethodCalculate.markEndTimeMs("handleMessage", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView$mAnimHandler$1");
    }
}
