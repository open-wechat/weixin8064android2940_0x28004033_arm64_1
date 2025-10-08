package x85;

import android.widget.FrameLayout;
import com.tencent.mm.voipmp.v2.render.VoIPMPVoIPVideoView;

/* loaded from: classes3.dex */
public final class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f421548d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ VoIPMPVoIPVideoView f421549e;

    public k(FrameLayout frameLayout, VoIPMPVoIPVideoView voIPMPVoIPVideoView) {
        this.f421548d = frameLayout;
        this.f421549e = voIPMPVoIPVideoView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FrameLayout frameLayout = this.f421548d;
        frameLayout.addView(this.f421549e, new FrameLayout.LayoutParams(frameLayout.getWidth(), frameLayout.getHeight()));
    }
}
