package tb5;

import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.l;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.w0;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import org.json.JSONArray;

/* loaded from: classes7.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final f f363403a;

    /* renamed from: b, reason: collision with root package name */
    public static final HashSet f363404b;

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f363405c;

    /* renamed from: d, reason: collision with root package name */
    public static final x0 f363406d;

    /* renamed from: e, reason: collision with root package name */
    public static q2 f363407e;

    /* renamed from: f, reason: collision with root package name */
    public static final sb5.a f363408f;

    static {
        f fVar = new f();
        f363403a = fVar;
        f363404b = new HashSet();
        f363405c = new HashMap();
        f363406d = y0.a(((b3) r3.a(null, 1, null)).plus(p1.f293216c).plus(new w0("page_event_detector_checker")));
        f363408f = new sb5.a();
        fVar.c("com.tencent.mm.live.core.core.player.FinderPageExitPlayerDetector");
        fVar.c("com.tencent.mm.plugin.finder.detector.FinderMMPlayerDetector");
        fVar.c("com.tencent.mm.live.core.core.player.FinderNewLivePlayerDetector");
    }

    public final void a(String detectorSource) {
        JSONArray jSONArray;
        o.g(detectorSource, "detectorSource");
        sb5.a aVar = f363408f;
        synchronized (aVar.f354633d) {
            jSONArray = new JSONArray();
            Iterator it = aVar.f354633d.iterator();
            while (it.hasNext()) {
                jSONArray.put((String) it.next());
            }
        }
        StringBuilder sb6 = new StringBuilder("start checkDetect checkJob: ");
        q2 q2Var = f363407e;
        sb6.append(q2Var != null ? Boolean.valueOf(((b3) q2Var).Q()) : null);
        sb6.append(" detectorSource: ");
        sb6.append(detectorSource);
        sb6.append(" traceDump: ");
        sb6.append(jSONArray);
        m2.j("PageEventDetectorManager", sb6.toString(), null);
        q2 q2Var2 = f363407e;
        if (q2Var2 != null) {
            o2.a(q2Var2, null, 1, null);
        }
        f363407e = l.d(f363406d, null, null, new e(detectorSource, jSONArray, null), 3, null);
    }

    public final Object b(Class cls) {
        o.g(cls, "cls");
        HashMap map = f363405c;
        if (map.get(cls) != null) {
            return map.get(cls);
        }
        throw new RuntimeException("current detector: " + cls.getSimpleName() + " need to register on init");
    }

    public final void c(String str) throws IllegalAccessException, InstantiationException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        Class<?> cls = Class.forName(str);
        Object objNewInstance = cls.getConstructor(new Class[0]).newInstance(new Object[0]);
        o.f(objNewInstance, "newInstance(...)");
        f363405c.put(cls, objNewInstance);
    }
}
