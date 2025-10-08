package pq3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.vfs.w6;
import java.util.HashMap;

/* loaded from: classes4.dex */
public final class c3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f329910d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f329911e;

    public c3(String str, String str2) {
        this.f329910d = str;
        this.f329911e = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.SnsFinderPostManager$saveFinderPostData$2");
        String strD = kk3.h.d(kk3.h.f290933a, null, null, 3, null);
        w6.c(this.f329910d, strD);
        SnsMethodCalculate.markStartTimeMs("access$getFinderData$p", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
        HashMap map = g3.f329943b;
        SnsMethodCalculate.markEndTimeMs("access$getFinderData$p", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
        String str = this.f329911e;
        v3 v3Var = (v3) map.get(str);
        if (v3Var != null) {
            SnsMethodCalculate.markStartTimeMs("setVideoPath", "com.tencent.mm.plugin.sns.SnsPostFinderData");
            v3Var.f330095c = strD;
            SnsMethodCalculate.markEndTimeMs("setVideoPath", "com.tencent.mm.plugin.sns.SnsPostFinderData");
        }
        jx3.b0 b0VarB = jx3.z.f284578a.b(str);
        if (b0VarB != null) {
            SnsMethodCalculate.markStartTimeMs("setVideoPath", "com.tencent.mm.plugin.sns.snstimeline.TimelineSessionPostInfo");
            b0VarB.f284495e = strD;
            SnsMethodCalculate.markEndTimeMs("setVideoPath", "com.tencent.mm.plugin.sns.snstimeline.TimelineSessionPostInfo");
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsFinderPostManager", "video path copy finish", null);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.SnsFinderPostManager$saveFinderPostData$2");
    }
}
