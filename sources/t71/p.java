package t71;

import com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoView;

/* loaded from: classes14.dex */
public class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f361981d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AbstractVideoView f361982e;

    public p(AbstractVideoView abstractVideoView, int i16) {
        this.f361982e = abstractVideoView;
        this.f361981d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractVideoView abstractVideoView = this.f361982e;
        abstractVideoView.getClass();
        int i16 = this.f361981d;
        abstractVideoView.r(i16);
        abstractVideoView.a(i16, true);
        abstractVideoView.getClass();
    }
}
