package vi0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class u0 {

    /* renamed from: a, reason: collision with root package name */
    public static final u0 f382095a = new u0();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f382096b = new HashMap();

    public final void a(String event, int i16, String tag, String msg) {
        kotlin.jvm.internal.o.g(event, "event");
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(msg, "msg");
        HashMap map = f382096b;
        Long l16 = (Long) map.get(event);
        if (l16 == null) {
            l16 = 0L;
        }
        long jLongValue = l16.longValue();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - jLongValue > i16 * 1000 || vs4.c.a()) {
            m2.j(tag, "LiveIntervalLogUtil: ".concat(msg), null);
            map.put(event, Long.valueOf(jCurrentTimeMillis));
        }
    }
}
