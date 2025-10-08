package lw3;

import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.mediabasic.data.MediaSingleInfo;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import ph5.c0;
import ui3.z;

/* loaded from: classes13.dex */
public final class t extends ki3.a {

    /* renamed from: f, reason: collision with root package name */
    public l53.d f301227f;

    /* renamed from: g, reason: collision with root package name */
    public l53.e f301228g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(z status) {
        super(status, null);
        kotlin.jvm.internal.o.g(status, "status");
    }

    @Override // ki3.r2
    public void s(RecordConfigProvider configProvider) {
        SnsMethodCalculate.markStartTimeMs("initLogic", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsExportPlugin");
        kotlin.jvm.internal.o.g(configProvider, "configProvider");
        l53.a aVar = l53.a.f296026d;
        String inputVideoPath = configProvider.A;
        kotlin.jvm.internal.o.f(inputVideoPath, "inputVideoPath");
        this.f301227f = new l53.d(c0.d(new MediaSingleInfo(aVar, inputVideoPath, null, 4, null)), null);
        String outputVideoPath = configProvider.B;
        kotlin.jvm.internal.o.f(outputVideoPath, "outputVideoPath");
        MediaSingleInfo mediaSingleInfo = new MediaSingleInfo(aVar, outputVideoPath, null, 4, null);
        l53.a aVar2 = l53.a.f296028f;
        String thumbPath = configProvider.C;
        kotlin.jvm.internal.o.f(thumbPath, "thumbPath");
        MediaSingleInfo mediaSingleInfo2 = new MediaSingleInfo(aVar2, thumbPath, null, 4, null);
        VideoTransPara videoParam = configProvider.f146462n;
        kotlin.jvm.internal.o.f(videoParam, "videoParam");
        this.f301228g = new l53.e(videoParam, c0.d(mediaSingleInfo, mediaSingleInfo2), null, 4, null);
        SnsMethodCalculate.markEndTimeMs("initLogic", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsExportPlugin");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object z(kotlin.coroutines.Continuation r23) {
        /*
            Method dump skipped, instructions count: 335
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: lw3.t.z(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
