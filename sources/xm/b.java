package xm;

import fq4.g;
import fq4.k;
import fq4.l;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public abstract class b {

    /* renamed from: c, reason: collision with root package name */
    public static final a f424772c = new a(null);

    /* renamed from: a, reason: collision with root package name */
    public final Map f424773a = new LinkedHashMap();

    /* renamed from: b, reason: collision with root package name */
    public final Map f424774b = new LinkedHashMap();

    public b() {
        g gVar = (g) this;
        try {
            a aVar = f424772c;
            gVar.f424773a.put(Integer.valueOf(aVar.a("", 1000000, 0)), fq4.b.class);
            gVar.f424773a.put(Integer.valueOf(aVar.a("", 1, 0)), k.class);
            gVar.f424773a.put(Integer.valueOf(aVar.a("", 43, 0)), l.class);
            gVar.f424773a.put(Integer.valueOf(aVar.a("", 3, 0)), fq4.c.class);
            gVar.f424773a.put(Integer.valueOf(aVar.a("", 49, 6)), fq4.a.class);
            gVar.f424774b.put(49, fq4.d.f232857d);
        } catch (Exception unused) {
        }
    }
}
