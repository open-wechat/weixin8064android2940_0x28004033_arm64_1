package nx3;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.c2;

/* loaded from: classes4.dex */
public class a extends BroadcastReceiver {

    /* renamed from: a */
    public final /* synthetic */ b f315100a;

    public a(b bVar) {
        this.f315100a = bVar;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        SnsMethodCalculate.markStartTimeMs("onReceive", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AbsVideoPlayComp$1");
        if (intent == null) {
            SnsMethodCalculate.markEndTimeMs("onReceive", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AbsVideoPlayComp$1");
            return;
        }
        try {
            boolean zEquals = "com.tencent.mm.adlanding.close_exposure_voice".equals(intent.getAction());
            b bVar = this.f315100a;
            if (zEquals) {
                if (!bVar.m().f315124d.equals(intent.getStringExtra("para_id"))) {
                    SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AbsVideoPlayComp");
                    bVar.getClass();
                    SnsMethodCalculate.markStartTimeMs("closeVoiceIfExposure", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AbsVideoPlayComp");
                    if (bVar.f315113v) {
                        bVar.N();
                    }
                    SnsMethodCalculate.markEndTimeMs("closeVoiceIfExposure", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AbsVideoPlayComp");
                    SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AbsVideoPlayComp");
                }
            } else if ("com.tencent.mm.adlanding.video.action.PAUSE_OR_RESUME".equals(intent.getAction())) {
                bVar.getClass();
                SnsMethodCalculate.markStartTimeMs("onProcessPauseOrResume", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AbsVideoPlayComp");
                int iG = c2.g(intent, "TRY_PAUSE_OR_RESUME", 0);
                if (iG == 1) {
                    if (bVar.S()) {
                        bVar.U();
                    }
                } else if (iG == 2 && !bVar.S()) {
                    bVar.V();
                }
                SnsMethodCalculate.markEndTimeMs("onProcessPauseOrResume", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AbsVideoPlayComp");
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onReceive", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AbsVideoPlayComp$1");
    }
}
