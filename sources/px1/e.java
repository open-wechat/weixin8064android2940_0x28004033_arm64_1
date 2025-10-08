package px1;

import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.Map;

/* loaded from: classes14.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f331642d;

    public e(f fVar) {
        this.f331642d = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        f fVar = this.f331642d;
        Map map = fVar.f331648e;
        if (map != null) {
            map.clear();
        }
        fVar.f331653j.clear();
        fVar.L = null;
        WeakReference weakReference = fVar.f331667x;
        if (weakReference != null) {
            weakReference.clear();
            fVar.f331667x = null;
        }
        fVar.f331666w = false;
        m2.j("HABBYGE-MALI.FeedMonitor", "freeOnDestroy: cost=%d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }
}
