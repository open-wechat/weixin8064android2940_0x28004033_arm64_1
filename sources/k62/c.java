package k62;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f286602a = new c();

    /* renamed from: b, reason: collision with root package name */
    public static final Map f286603b = Collections.synchronizedMap(new HashMap());

    /* renamed from: c, reason: collision with root package name */
    public static final Map f286604c = Collections.synchronizedMap(new HashMap());

    /* renamed from: d, reason: collision with root package name */
    public static final Map f286605d = Collections.synchronizedMap(new HashMap());

    /* renamed from: e, reason: collision with root package name */
    public static final Map f286606e = Collections.synchronizedMap(new HashMap());

    public final boolean a(long j16) {
        Long l16 = (Long) f286606e.get(Long.valueOf(j16));
        if (l16 != null) {
            return System.currentTimeMillis() - l16.longValue() < 60000;
        }
        return true;
    }

    public final void b(long j16, a data) {
        o.g(data, "data");
        m2.j("FinderLiveFeedDataCnl", "saveFeedData feedId: " + j16, null);
        Map channelMap = f286603b;
        o.f(channelMap, "channelMap");
        channelMap.put(Long.valueOf(j16), data);
        Map channelSaveTimeMap = f286606e;
        o.f(channelSaveTimeMap, "channelSaveTimeMap");
        channelSaveTimeMap.put(Long.valueOf(j16), Long.valueOf(System.currentTimeMillis()));
    }
}
