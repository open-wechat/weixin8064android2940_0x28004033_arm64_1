package j85;

import android.widget.FrameLayout;
import com.tencent.mm.voipmp.render.ILinkVoIPVideoView;

/* loaded from: classes3.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f278558d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ILinkVoIPVideoView f278559e;

    public c(FrameLayout frameLayout, ILinkVoIPVideoView iLinkVoIPVideoView) {
        this.f278558d = frameLayout;
        this.f278559e = iLinkVoIPVideoView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FrameLayout frameLayout = this.f278558d;
        frameLayout.addView(this.f278559e, new FrameLayout.LayoutParams(frameLayout.getWidth(), frameLayout.getHeight()));
    }
}
