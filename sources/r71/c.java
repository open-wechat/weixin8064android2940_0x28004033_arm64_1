package r71;

import com.tencent.mm.plugin.appbrand.jsapi.video.progressbar.AdVideoPlayerLoadingBar;

/* loaded from: classes14.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AdVideoPlayerLoadingBar f342938d;

    public c(AdVideoPlayerLoadingBar adVideoPlayerLoadingBar) {
        this.f342938d = adVideoPlayerLoadingBar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f342938d.e();
    }
}
