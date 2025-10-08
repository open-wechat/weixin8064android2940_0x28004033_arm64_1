package k71;

import com.tencent.mm.plugin.appbrand.jsapi.video.danmu.DanmuView;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes12.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f286726d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ DanmuView f286727e;

    public e(DanmuView danmuView, List list) {
        this.f286727e = danmuView;
        this.f286726d = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f286727e.f78672q) {
            ((LinkedList) this.f286727e.f78672q).addAll(this.f286726d);
        }
        synchronized (this.f286727e.f78673r) {
            ((LinkedList) this.f286727e.f78673r).addAll(this.f286726d);
        }
        this.f286727e.postInvalidate();
    }
}
