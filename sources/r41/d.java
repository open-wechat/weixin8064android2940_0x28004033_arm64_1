package r41;

import com.tencent.magicbrush.ui.MagicBrushView;
import com.tencent.mm.plugin.appbrand.x0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public final class d {

    /* renamed from: c, reason: collision with root package name */
    public static final b f341919c = new b(null);

    /* renamed from: d, reason: collision with root package name */
    public static final HashMap f341920d = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    public final String f341921a;

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f341922b;

    public d(String appId) {
        kotlin.jvm.internal.o.g(appId, "appId");
        this.f341921a = appId;
        x0.a(appId, new a(this));
        this.f341922b = new ConcurrentHashMap();
    }

    public final void a(int i16, MagicBrushView view) {
        kotlin.jvm.internal.o.g(view, "view");
        this.f341922b.put(Integer.valueOf(i16), new c(view));
    }

    public final void b(int i16) {
        c cVar = (c) this.f341922b.get(Integer.valueOf(i16));
        if (cVar == null) {
            return;
        }
        cVar.f341918b = false;
    }

    public final void c(int i16) {
        c cVar = (c) this.f341922b.get(Integer.valueOf(i16));
        if (cVar == null) {
            return;
        }
        cVar.f341918b = true;
    }

    public final int d() {
        ConcurrentHashMap concurrentHashMap = this.f341922b;
        int i16 = 0;
        if (!concurrentHashMap.isEmpty()) {
            Iterator it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                if (((c) ((Map.Entry) it.next()).getValue()).f341918b) {
                    i16++;
                }
            }
        }
        return i16;
    }
}
