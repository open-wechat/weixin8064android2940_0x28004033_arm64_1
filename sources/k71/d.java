package k71;

import com.tencent.mm.plugin.appbrand.jsapi.video.danmu.DanmuView;
import java.util.LinkedList;

/* loaded from: classes12.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f286724d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ DanmuView f286725e;

    public d(DanmuView danmuView, h hVar) {
        this.f286725e = danmuView;
        this.f286724d = hVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f286725e.f78673r) {
            int i16 = 0;
            while (true) {
                if (i16 >= ((LinkedList) this.f286725e.f78673r).size()) {
                    break;
                }
                if (((a) this.f286724d).f286719h <= ((a) ((h) ((LinkedList) this.f286725e.f78673r).get(i16))).f286719h) {
                    ((LinkedList) this.f286725e.f78673r).add(i16, this.f286724d);
                    break;
                }
                i16++;
            }
        }
    }
}
