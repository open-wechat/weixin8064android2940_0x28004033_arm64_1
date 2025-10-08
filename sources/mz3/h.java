package mz3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VideoExportStateView f307847d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f307848e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f307849f;

    public h(VideoExportStateView videoExportStateView, String str, int i16) {
        this.f307847d = videoExportStateView;
        this.f307848e = str;
        this.f307849f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView$updateProgress$1");
        a aVar = VideoExportStateView.f159192i;
        SnsMethodCalculate.markStartTimeMs("access$loadLayout", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView");
        VideoExportStateView videoExportStateView = this.f307847d;
        videoExportStateView.e();
        SnsMethodCalculate.markEndTimeMs("access$loadLayout", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView");
        a aVar2 = VideoExportStateView.f159192i;
        String str = this.f307848e;
        int i16 = this.f307849f;
        a.a(aVar2, str, i16);
        if (i16 >= 100) {
            videoExportStateView.f(str, "");
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView$updateProgress$1");
            return;
        }
        lq1.a.a(videoExportStateView, g.f307846a);
        SnsMethodCalculate.markStartTimeMs("access$getTask$p", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView");
        de5.c cVar = videoExportStateView.f159197g;
        SnsMethodCalculate.markEndTimeMs("access$getTask$p", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView");
        if (cVar != null) {
            cVar.cancel(false);
        }
        videoExportStateView.setVisibility(0);
        VideoExportStateView.a(videoExportStateView).setVisibility(0);
        VideoExportStateView.b(videoExportStateView).setVisibility(8);
        VideoExportStateView.a(videoExportStateView).setProgress(i16);
        VideoExportStateView.d(videoExportStateView).setText(is4.a.r(videoExportStateView.getContext(), R.string.o9a));
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView$updateProgress$1");
    }
}
