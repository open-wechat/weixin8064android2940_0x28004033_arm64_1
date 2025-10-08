package ke;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes8.dex */
public final class d1 {

    /* renamed from: a, reason: collision with root package name */
    public static final d1 f288582a = new d1();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f288583b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f288584c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public static final HashMap f288585d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public static di5.a f288586e;

    public final synchronized void a(long j16) {
        m2.j("SkylineManager", "init " + j16, null);
        HashMap map = f288583b;
        if (((b1) map.get(Long.valueOf(j16))) == null) {
            map.put(Long.valueOf(j16), new b1(j16));
        }
    }
}
