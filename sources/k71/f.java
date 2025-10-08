package k71;

import com.tencent.mm.plugin.appbrand.jsapi.video.danmu.DanmuView;
import java.util.LinkedList;

/* loaded from: classes12.dex */
public class f implements de5.h {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f286728d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ DanmuView f286729e;

    public f(DanmuView danmuView, int i16) {
        this.f286729e = danmuView;
        this.f286728d = i16;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "DanmuView-seekToPlayTime";
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f286729e.f78672q) {
            for (int size = ((LinkedList) this.f286729e.f78673r).size() - 1; size >= 0; size--) {
                h hVar = (h) ((LinkedList) this.f286729e.f78673r).get(size);
                if (((a) hVar).f286719h < this.f286728d) {
                    break;
                }
                ((LinkedList) this.f286729e.f78672q).addFirst(hVar);
            }
        }
        this.f286729e.g();
    }
}
