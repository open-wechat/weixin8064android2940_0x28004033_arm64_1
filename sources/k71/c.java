package k71;

import com.tencent.mm.plugin.appbrand.jsapi.video.danmu.DanmuView;

/* loaded from: classes12.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DanmuView f286723d;

    public c(DanmuView danmuView) {
        this.f286723d = danmuView;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f286723d.f78676u = false;
        this.f286723d.invalidate();
    }
}
