package cl2;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public final class g0 {

    /* renamed from: a, reason: collision with root package name */
    public static final g0 f24678a = new g0();

    /* renamed from: b, reason: collision with root package name */
    public static final Map f24679b = new LinkedHashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final int f24680c = 5;

    public final f0 a(String userName) {
        f0 f0Var;
        kotlin.jvm.internal.o.g(userName, "userName");
        synchronized (this) {
            f0Var = (f0) ((LinkedHashMap) f24679b).get(userName);
        }
        return f0Var;
    }
}
