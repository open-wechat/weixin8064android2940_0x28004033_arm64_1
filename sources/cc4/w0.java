package cc4;

import com.tencent.mm.plugin.mmsight.segment.k1;
import com.tencent.mm.plugin.vlog.ui.thumb.TrackCropView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class w0 implements k1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TrackCropView f22909a;

    public w0(TrackCropView trackCropView) {
        this.f22909a = trackCropView;
    }

    @Override // com.tencent.mm.plugin.mmsight.segment.k1
    public void a(boolean z16) {
        TrackCropView trackCropView = this.f22909a;
        TrackCropView.a(trackCropView);
        m2.j(trackCropView.f165997d, "onMove: " + z16 + ", " + trackCropView.f166006p + ", " + trackCropView.f166007q, null);
        t0 callback = trackCropView.getCallback();
        if (callback != null) {
            callback.a(trackCropView.f166006p, trackCropView.f166007q);
        }
        if (z16) {
            t0 callback2 = trackCropView.getCallback();
            if (callback2 != null) {
                callback2.seekTo(trackCropView.f166006p);
            }
            trackCropView.setProgress(trackCropView.f166006p);
            return;
        }
        t0 callback3 = trackCropView.getCallback();
        if (callback3 != null) {
            callback3.seekTo(trackCropView.f166007q);
        }
        trackCropView.setProgress(trackCropView.f166007q);
    }

    @Override // com.tencent.mm.plugin.mmsight.segment.k1
    public void b(boolean z16) {
        t0 callback = this.f22909a.getCallback();
        if (callback != null) {
            callback.pause();
        }
    }

    @Override // com.tencent.mm.plugin.mmsight.segment.k1
    public void c(boolean z16) {
        TrackCropView trackCropView = this.f22909a;
        trackCropView.setCutCnt(trackCropView.getCutCnt() + 1);
        TrackCropView.a(trackCropView);
        m2.j(trackCropView.f165997d, "onScrollStateChanged: " + trackCropView.f166006p + ", " + trackCropView.f166007q, null);
        t0 callback = trackCropView.getCallback();
        if (callback != null) {
            callback.b(trackCropView.f166006p, trackCropView.f166007q);
        }
    }
}
