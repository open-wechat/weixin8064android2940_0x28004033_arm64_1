package x61;

import android.content.Context;
import java.util.Map;

/* loaded from: classes8.dex */
public final class c1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public static final c1 f420926d = new c1();

    public c1() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        Context context = (Context) obj;
        Map outRes = (Map) obj2;
        kotlin.jvm.internal.o.g(outRes, "outRes");
        if (context != null) {
            outRes.put("locationAuthorized", i1.a(j1.f420946b, ue.u.b(context, null, "android.permission.ACCESS_FINE_LOCATION")));
        }
        return oh5.f0.f319900a;
    }
}
