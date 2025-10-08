package vz3;

import android.animation.ObjectAnimator;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragViewContainer;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class e extends Handler {

    /* renamed from: a */
    public final /* synthetic */ f f387552a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, Looper looper) {
        super(looper);
        this.f387552a = fVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        SnsMethodCalculate.markStartTimeMs("handleMessage", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness$2");
        long j16 = message.arg1;
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness");
        f fVar = this.f387552a;
        fVar.getClass();
        SnsMethodCalculate.markStartTimeMs("handleVideoPlaying", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness");
        if (fVar.B == 0) {
            fVar.B = System.currentTimeMillis();
        }
        if (fVar.f387557u == null) {
            SnsMethodCalculate.markEndTimeMs("handleVideoPlaying", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness");
        } else {
            fVar.w();
            uq3.k kVar = fVar.f387557u;
            if (j16 < kVar.f374957a || j16 > kVar.f374958b) {
                fVar.f387553q.setDragEnabled(false);
                fVar.f387553q.b(true);
            } else {
                fVar.f387553q.setDragEnabled(true);
                AdDragViewContainer adDragViewContainer = fVar.f387553q;
                adDragViewContainer.getClass();
                SnsMethodCalculate.markStartTimeMs("showDragView", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragViewContainer");
                if (adDragViewContainer.f153778m.getVisibility() != 0) {
                    m2.j("AdDragViewContainer", "showDragView", null);
                    adDragViewContainer.d();
                    adDragViewContainer.f153778m.setVisibility(0);
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(adDragViewContainer.f153778m, "alpha", 0.0f, 1.0f);
                    objectAnimatorOfFloat.setDuration(300L);
                    objectAnimatorOfFloat.start();
                }
                SnsMethodCalculate.markEndTimeMs("showDragView", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragViewContainer");
            }
            SnsMethodCalculate.markEndTimeMs("handleVideoPlaying", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness");
        }
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness");
        SnsMethodCalculate.markEndTimeMs("handleMessage", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness$2");
    }
}
