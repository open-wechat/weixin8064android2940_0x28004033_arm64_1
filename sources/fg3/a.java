package fg3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class a {

    /* renamed from: b, reason: collision with root package name */
    public static long f229201b;

    /* renamed from: a, reason: collision with root package name */
    public static final a f229200a = new a();

    /* renamed from: c, reason: collision with root package name */
    public static final Map f229202c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public static final ArrayList f229203d = new ArrayList();

    public final void a(b event) {
        o.g(event, "event");
        if (!event.f229205b) {
            f229203d.add(event);
            return;
        }
        ((HashMap) f229202c).put(Integer.valueOf(event.f229204a), event);
    }
}
