package ai0;

import android.view.TextureView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.ui.TXCloudVideoView;

/* loaded from: classes13.dex */
public class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h f3637d;

    public g(h hVar) {
        this.f3637d = hVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        h hVar = this.f3637d;
        TXCloudVideoView tXCloudVideoView = hVar.f3630j;
        if (tXCloudVideoView != null) {
            TextureView videoView = tXCloudVideoView.getVideoView();
            m2.j(hVar.f3638k, "release oldView: " + videoView, null);
            if (videoView != null) {
                m2.j(hVar.f3638k, "release reset", null);
                tXCloudVideoView.removeVideoView();
                videoView.setSurfaceTextureListener(null);
            }
        }
    }
}
