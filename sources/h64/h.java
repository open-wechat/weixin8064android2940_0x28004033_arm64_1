package h64;

import java.util.HashMap;
import java.util.List;

/* loaded from: classes8.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public static final h f259431a = new h();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f259432b;

    static {
        HashMap map = new HashMap();
        map.put("5", b.f259411a);
        map.put("7", e.f259421a);
        f259432b = map;
    }

    public final void a(List reqInfos, di5.a callback) {
        kotlin.jvm.internal.o.g(reqInfos, "reqInfos");
        kotlin.jvm.internal.o.g(callback, "callback");
        if (reqInfos.isEmpty()) {
            callback.invoke();
            return;
        }
        try {
            e64.j0 j0Var = (e64.j0) reqInfos.remove(0);
            c cVar = (c) f259432b.get(j0Var.f219189d);
            if (cVar != null) {
                cVar.a(j0Var, new f(reqInfos, callback));
            } else {
                a(reqInfos, callback);
            }
        } catch (Throwable unused) {
            a(reqInfos, callback);
        }
    }
}
