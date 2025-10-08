package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sight.decode.ui.VideoPlayView;
import com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes4.dex */
public class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f154348d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f154349e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m0 f154350f;

    public d0(m0 m0Var, String str, String str2) {
        this.f154350f = m0Var;
        this.f154348d = str;
        this.f154349e = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.DownloadManager$4");
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.model.DownloadManager");
        m0 m0Var = this.f154350f;
        Set set = m0Var.f154690k;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.model.DownloadManager");
        if (set != null) {
            SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.model.DownloadManager");
            Set set2 = m0Var.f154690k;
            SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.model.DownloadManager");
            Iterator it = ((HashSet) set2).iterator();
            while (it.hasNext()) {
                g0 g0Var = (g0) it.next();
                if (g0Var != null) {
                    VideoAdPlayerUI videoAdPlayerUI = (VideoAdPlayerUI) g0Var;
                    SnsMethodCalculate.markStartTimeMs("onSightProgress", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoPlayerUI", "isPlaying " + videoAdPlayerUI.f157930f.isPlaying(), null);
                    if (videoAdPlayerUI.f157930f.isPlaying()) {
                        SnsMethodCalculate.markEndTimeMs("onSightProgress", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
                    } else {
                        videoAdPlayerUI.f157930f.setLoop(false);
                        String f164603m = videoAdPlayerUI.f157930f.getF164603m();
                        String str = this.f154349e;
                        boolean zEquals = str.equals(f164603m);
                        String str2 = this.f154348d;
                        if (zEquals) {
                            VideoPlayView videoPlayView = videoAdPlayerUI.f157930f;
                            videoPlayView.f(videoPlayView.getLastProgresstime());
                            videoAdPlayerUI.f157930f.h(true);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoPlayerUI", "onSightProgressstart " + str2 + " path: " + str, null);
                        } else {
                            videoAdPlayerUI.f157930f.setVideoPath(str);
                            VideoPlayView videoPlayView2 = videoAdPlayerUI.f157930f;
                            videoPlayView2.f(videoPlayView2.getLastProgresstime());
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoPlayerUI", "onSightProgresssetVideoPath " + str2 + " path: " + str, null);
                        }
                        SnsMethodCalculate.markEndTimeMs("onSightProgress", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
                    }
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.DownloadManager$4");
    }
}
