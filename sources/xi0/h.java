package xi0;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public static final h f423953a = new h();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f423954b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final Map f423955c = Collections.synchronizedMap(new HashMap());

    /* renamed from: d, reason: collision with root package name */
    public static final HashMap f423956d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public static final HashMap f423957e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public static final HashMap f423958f = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    public static final Map f423959g = Collections.synchronizedMap(new HashMap());

    public final void a() {
        Map liveMessageCallbacks = f423955c;
        kotlin.jvm.internal.o.f(liveMessageCallbacks, "liveMessageCallbacks");
        synchronized (liveMessageCallbacks) {
            Iterator it = liveMessageCallbacks.entrySet().iterator();
            while (it.hasNext()) {
                ((di5.a) ((Map.Entry) it.next()).getValue()).invoke();
            }
        }
    }

    public final void b() {
        Map liveSlowMessageCallbacks = f423959g;
        kotlin.jvm.internal.o.f(liveSlowMessageCallbacks, "liveSlowMessageCallbacks");
        synchronized (liveSlowMessageCallbacks) {
            Iterator it = liveSlowMessageCallbacks.entrySet().iterator();
            while (it.hasNext()) {
                ((di5.a) ((Map.Entry) it.next()).getValue()).invoke();
            }
        }
    }

    public final void c(String key, di5.a callback) {
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(callback, "callback");
        Map liveMessageCallbacks = f423955c;
        kotlin.jvm.internal.o.f(liveMessageCallbacks, "liveMessageCallbacks");
        liveMessageCallbacks.put(key, callback);
    }

    public final void d(String key, di5.a callback) {
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(callback, "callback");
        Map liveSlowMessageCallbacks = f423959g;
        kotlin.jvm.internal.o.f(liveSlowMessageCallbacks, "liveSlowMessageCallbacks");
        liveSlowMessageCallbacks.put(key, callback);
    }

    public final void e() {
        f423955c.clear();
        f423959g.clear();
        f423956d.clear();
        f423957e.clear();
        f423954b.clear();
        f423958f.clear();
    }
}
