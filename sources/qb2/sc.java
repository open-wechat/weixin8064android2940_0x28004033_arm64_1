package qb2;

import java.util.HashMap;

/* loaded from: classes3.dex */
public final class sc {

    /* renamed from: a, reason: collision with root package name */
    public static final sc f334915a = new sc();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f334916b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f334917c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public static final HashMap f334918d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public static final HashMap f334919e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public static final HashMap f334920f = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    public static final HashMap f334921g = new HashMap();

    /* renamed from: h, reason: collision with root package name */
    public static final HashMap f334922h = new HashMap();

    public final void a(String key, di5.a aVar) {
        kotlin.jvm.internal.o.g(key, "key");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveSysMsgCallback", "register close live callback", null);
        if (aVar != null) {
            HashMap map = f334919e;
            if (map.get(key) == null) {
                map.put(key, aVar);
            }
        }
    }

    public final void b() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveSysMsgCallback", "release callback", null);
        f334916b.clear();
        f334917c.clear();
        f334918d.clear();
        f334919e.clear();
        f334920f.clear();
        f334921g.clear();
        f334922h.clear();
    }
}
