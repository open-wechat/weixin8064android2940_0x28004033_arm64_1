package mz3;

import com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import di5.l;
import java.util.HashMap;

/* loaded from: classes4.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f307842d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ VideoExportStateView f307843e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f307844f;

    public e(String str, VideoExportStateView videoExportStateView, String str2) {
        this.f307842d = str;
        this.f307843e = videoExportStateView;
        this.f307844f = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView$publishSuccess$2");
        a aVar = VideoExportStateView.f159192i;
        SnsMethodCalculate.markStartTimeMs("access$removeUploadSight", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView$Companion");
        SnsMethodCalculate.markStartTimeMs("removeUploadSight", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView$Companion");
        HashMap mapC = VideoExportStateView.c();
        String str = this.f307842d;
        mapC.remove(str);
        SnsMethodCalculate.markEndTimeMs("removeUploadSight", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView$Companion");
        SnsMethodCalculate.markEndTimeMs("access$removeUploadSight", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView$Companion");
        d dVar = new d(this.f307844f);
        VideoExportStateView videoExportStateView = this.f307843e;
        lq1.a.a(videoExportStateView, dVar);
        videoExportStateView.setVisibility(8);
        l publishHideListener = videoExportStateView.getPublishHideListener();
        if (publishHideListener != null) {
            publishHideListener.invoke(str);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView$publishSuccess$2");
    }
}
