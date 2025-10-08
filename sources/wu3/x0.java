package wu3;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes4.dex */
public final class x0 extends Handler {

    /* renamed from: a */
    public final /* synthetic */ z0 f417527a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(z0 z0Var, Looper looper) {
        super(looper);
        this.f417527a = z0Var;
    }

    @Override // android.os.Handler
    public void handleMessage(Message msg) {
        SnsMethodCalculate.markStartTimeMs("handleMessage", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookVideoManager$mVideoPlayNotifyHandler$1");
        kotlin.jvm.internal.o.g(msg, "msg");
        int i16 = msg.what;
        z0 z0Var = this.f417527a;
        if (i16 == 1) {
            int i17 = msg.arg1;
            int i18 = msg.arg2;
            SnsMethodCalculate.markStartTimeMs("access$getMAdLookbookStatistic$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookVideoManager");
            v0 v0Var = z0Var.f417533a;
            SnsMethodCalculate.markEndTimeMs("access$getMAdLookbookStatistic$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookVideoManager");
            v0Var.getClass();
            SnsMethodCalculate.markStartTimeMs("onGetVideoDuration", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic");
            u0 u0VarD = v0Var.d(i17);
            SnsMethodCalculate.markStartTimeMs("setDurationMs", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic$ItemData");
            u0VarD.f417508a = i18;
            SnsMethodCalculate.markEndTimeMs("setDurationMs", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic$ItemData");
            m2.j("AdLookbookStatistic.videoPlay", "onGetVideoDuration, pos=" + i17 + ", duration=" + v0Var.d(i17).b(), null);
            SnsMethodCalculate.markEndTimeMs("onGetVideoDuration", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic");
        } else if (i16 == 2) {
            int i19 = msg.arg1;
            SnsMethodCalculate.markStartTimeMs("access$getMAdLookbookStatistic$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookVideoManager");
            v0 v0Var2 = z0Var.f417533a;
            SnsMethodCalculate.markEndTimeMs("access$getMAdLookbookStatistic$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookVideoManager");
            v0Var2.getClass();
            SnsMethodCalculate.markStartTimeMs("onVideoPlayComplete", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic");
            u0 u0VarD2 = v0Var2.d(i19);
            int iD = u0VarD2.d() + 1;
            SnsMethodCalculate.markStartTimeMs("setFinishPlayCount", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic$ItemData");
            u0VarD2.f417509b = iD;
            SnsMethodCalculate.markEndTimeMs("setFinishPlayCount", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic$ItemData");
            if (u0VarD2.e() > 0 && u0VarD2.e() < u0VarD2.b()) {
                m2.j("AdLookbookStatistic.videoPlay", "adjust currentPlayTimeMs=" + u0VarD2.e() + ", duration=" + u0VarD2.b(), null);
                u0VarD2.h(u0VarD2.b());
            }
            m2.j("AdLookbookStatistic.videoPlay", "onVideoPlayComplete, pos=" + i19 + ", finishCount=" + u0VarD2.d() + ", totalPlayTime=" + u0VarD2.g(), null);
            SnsMethodCalculate.markEndTimeMs("onVideoPlayComplete", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic");
        } else if (i16 == 3) {
            int i26 = msg.arg1;
            int i27 = msg.arg2;
            Integer numValueOf = Integer.valueOf(i27);
            SnsMethodCalculate.markStartTimeMs("access$getMPlayingTimeMap$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookVideoManager");
            HashMap map = z0Var.f417535c;
            SnsMethodCalculate.markEndTimeMs("access$getMPlayingTimeMap$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookVideoManager");
            map.put(Integer.valueOf(msg.arg1), numValueOf);
            SnsMethodCalculate.markStartTimeMs("access$getMAdLookbookStatistic$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookVideoManager");
            SnsMethodCalculate.markEndTimeMs("access$getMAdLookbookStatistic$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookVideoManager");
            v0 v0Var3 = z0Var.f417533a;
            v0Var3.getClass();
            SnsMethodCalculate.markStartTimeMs("onVideoPlaying", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic");
            u0 u0VarD3 = v0Var3.d(i26);
            if (u0VarD3.f() == 0) {
                u0VarD3.e();
                u0VarD3.i(1);
            }
            if (i27 + 1000 < u0VarD3.e()) {
                int iG = u0VarD3.g() + u0VarD3.e();
                SnsMethodCalculate.markStartTimeMs("setPlayTotalTimeMs", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic$ItemData");
                u0VarD3.f417510c = iG;
                SnsMethodCalculate.markEndTimeMs("setPlayTotalTimeMs", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic$ItemData");
                u0VarD3.i(u0VarD3.f() + 1);
                u0VarD3.g();
            }
            u0VarD3.e();
            u0VarD3.b();
            u0VarD3.f();
            u0VarD3.g();
            u0VarD3.h(i27);
            SnsMethodCalculate.markStartTimeMs("getMaxPlayTimeMs", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic$ItemData");
            int i28 = u0VarD3.f417511d;
            SnsMethodCalculate.markEndTimeMs("getMaxPlayTimeMs", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic$ItemData");
            if (i28 < i27) {
                SnsMethodCalculate.markStartTimeMs("setMaxPlayTimeMs", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic$ItemData");
                u0VarD3.f417511d = i27;
                SnsMethodCalculate.markEndTimeMs("setMaxPlayTimeMs", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic$ItemData");
            }
            SnsMethodCalculate.markEndTimeMs("onVideoPlaying", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic");
        }
        SnsMethodCalculate.markEndTimeMs("handleMessage", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookVideoManager$mVideoPlayNotifyHandler$1");
    }
}
