package ti0;

import com.tencent.mm.live.core.trtc.TRTCVideoRatioLayout;

/* loaded from: classes3.dex */
public final class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ TRTCVideoRatioLayout f364675d;

    public d(TRTCVideoRatioLayout tRTCVideoRatioLayout) {
        this.f364675d = tRTCVideoRatioLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f364675d.f64583r = true;
    }
}
