package k71;

import com.tencent.mm.plugin.appbrand.jsapi.video.danmu.DanmuView;

/* loaded from: classes12.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DanmuView f286722d;

    public b(DanmuView danmuView) {
        this.f286722d = danmuView;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f286722d.f78676u = true;
    }
}
