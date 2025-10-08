package ma1;

import java.util.HashMap;
import java.util.Map;
import pa1.k;
import pa1.l;
import pa1.n;
import pa1.o;

/* loaded from: classes8.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f303672a = new HashMap();

    static {
        a(new pa1.b());
        a(new pa1.i());
        a(new l());
        a(new o());
        a(new n());
        a(new pa1.f());
        a(new pa1.e());
        a(new k());
        a(new pa1.a());
        a(new pa1.c());
        a(new pa1.d());
        a(new pa1.g());
    }

    public static void a(na1.a aVar) {
        f303672a.put(Integer.valueOf(aVar.a()), aVar);
    }
}
