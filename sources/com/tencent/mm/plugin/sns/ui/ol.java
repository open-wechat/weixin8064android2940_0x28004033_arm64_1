package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class ol implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pl f160144d;

    public ol(pl plVar) {
        this.f160144d = plVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity$16$1");
        Intent intent = new Intent();
        pl plVar = this.f160144d;
        SnsOnlineVideoActivity snsOnlineVideoActivity = plVar.f160227a;
        int i16 = SnsOnlineVideoActivity.f157536t1;
        SnsMethodCalculate.markStartTimeMs("access$2100", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        boolean z16 = snsOnlineVideoActivity.H;
        SnsMethodCalculate.markEndTimeMs("access$2100", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        intent.putExtra("sns_update_preview_video_del", z16);
        plVar.f160227a.setResult(-1, intent);
        SnsOnlineVideoActivity snsOnlineVideoActivity2 = plVar.f160227a;
        SnsMethodCalculate.markStartTimeMs("access$3402", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        snsOnlineVideoActivity2.Q = true;
        SnsMethodCalculate.markEndTimeMs("access$3402", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        plVar.f160227a.finish();
        plVar.f160227a.overridePendingTransition(0, 0);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity$16$1");
    }
}
