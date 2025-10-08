package fr0;

import com.tencent.maas.camstudio.frame.VideoFrame;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ o f232936d;

    /* renamed from: e */
    public final /* synthetic */ VideoFrame f232937e;

    public m(o oVar, VideoFrame videoFrame) {
        this.f232936d = oVar;
        this.f232937e = videoFrame;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o oVar = this.f232936d;
        if (oVar.f232942g == null) {
            return;
        }
        ArrayList arrayList = (ArrayList) oVar.f232953u;
        VideoFrame videoFrame = this.f232937e;
        if (arrayList.remove(videoFrame)) {
            ((c) videoFrame).f232899a.close();
        } else {
            m2.e("TextureVideoFrameSender", "releaseCapturedFrame: frame not found", null);
        }
    }
}
