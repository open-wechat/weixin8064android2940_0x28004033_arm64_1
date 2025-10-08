package xm2;

import android.content.Context;
import com.tencent.mm.plugin.finder.video.FinderVideoView;
import com.tencent.mm.pluginsdk.ui.tools.SynchronizedVideoPlayTextureView;

/* loaded from: classes4.dex */
public final class b9 extends SynchronizedVideoPlayTextureView {
    public final /* synthetic */ FinderVideoView L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b9(Context context, FinderVideoView finderVideoView) {
        super(context);
        this.L = finderVideoView;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.SynchronizedVideoPlayTextureView
    public int getBusinessType() {
        return 1;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.SynchronizedVideoPlayTextureView, com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView, com.tencent.mm.pluginsdk.ui.tools.w3
    public void setVideoPath(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.VideoView", "[setVideoPath] " + this.L.getDefaultLog(), null);
        super.setVideoPath(str);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.SynchronizedVideoPlayTextureView, com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView, com.tencent.mm.pluginsdk.ui.tools.w3
    public void stop() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.VideoView", "[stop] " + this.L.getDefaultLog(), null);
        super.stop();
    }
}
