package xm2;

import com.tencent.mm.plugin.finder.video.FinderRecordPluginLayout;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;

/* loaded from: classes13.dex */
public final class w4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderRecordPluginLayout f425251d;

    public w4(FinderRecordPluginLayout finderRecordPluginLayout) {
        this.f425251d = finderRecordPluginLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecordConfigProvider recordConfigProvider = this.f425251d.B;
        com.tencent.mm.vfs.w6.h(recordConfigProvider != null ? recordConfigProvider.D : null);
    }
}
