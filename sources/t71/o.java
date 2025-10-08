package t71;

import com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoView;

/* loaded from: classes14.dex */
public class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractVideoView f361980d;

    public o(AbstractVideoView abstractVideoView) {
        this.f361980d = abstractVideoView;
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractVideoView abstractVideoView = this.f361980d;
        try {
            abstractVideoView.r(0);
            abstractVideoView.s(abstractVideoView.isPlaying());
        } catch (Throwable unused) {
        }
    }
}
