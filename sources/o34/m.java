package o34;

import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import pk0.f0;

/* loaded from: classes3.dex */
public final class m {

    /* renamed from: b */
    public static p f316350b;

    /* renamed from: e */
    public static final di5.a f316353e;

    /* renamed from: a */
    public static final m f316349a = new m();

    /* renamed from: c */
    public static final oh5.g f316351c = oh5.h.a(i.f316346d);

    /* renamed from: d */
    public static final oh5.g f316352d = oh5.h.a(j.f316347d);

    static {
        m2.j("MicroMsg.SurfaceApp.MagicLiveCardMgr", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
        f316353e = g.f316344d;
    }

    public final synchronized void a(long j16) {
        m2.j("MicroMsg.SurfaceApp.MagicLiveCardMgr", "cleanup", null);
        if (f316350b != null && c()) {
            oh5.g gVar = f316351c;
            q3 q3Var = (q3) ((oh5.n) gVar).getValue();
            di5.a aVar = f316353e;
            q3Var.removeCallbacks(new l(aVar));
            ((q3) ((oh5.n) gVar).getValue()).postUIDelayed(new l(aVar), j16);
            return;
        }
        m2.e("MicroMsg.SurfaceApp.MagicLiveCardMgr", "cleanup not registered or not open", null);
    }

    public final synchronized void b() {
        m2.j("MicroMsg.SurfaceApp.MagicLiveCardMgr", "destroy", null);
        p pVar = f316350b;
        if (pVar != null) {
            ConcurrentHashMap concurrentHashMap = pVar.f327893p;
            Iterator it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                ((f0) ((Map.Entry) it.next()).getValue()).c();
            }
            concurrentHashMap.clear();
        }
        a(0L);
    }

    public final boolean c() {
        return ((Boolean) ((oh5.n) f316352d).getValue()).booleanValue();
    }
}
