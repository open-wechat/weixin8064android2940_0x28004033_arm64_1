package k9;

import android.media.MediaCodec;
import android.os.Handler;

/* loaded from: classes13.dex */
public final class h implements MediaCodec.OnFrameRenderedListener {

    /* renamed from: a */
    public final /* synthetic */ i f287739a;

    public h(i iVar, MediaCodec mediaCodec, f fVar) {
        this.f287739a = iVar;
        mediaCodec.setOnFrameRenderedListener(this, new Handler());
    }

    @Override // android.media.MediaCodec.OnFrameRenderedListener
    public void onFrameRendered(MediaCodec mediaCodec, long j16, long j17) {
        i iVar = this.f287739a;
        if (this != iVar.M1) {
            return;
        }
        iVar.Q();
    }
}
