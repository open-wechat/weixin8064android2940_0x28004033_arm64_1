package f60;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import wk5.i0;

/* loaded from: classes.dex */
public final class a0 {

    /* renamed from: b, reason: collision with root package name */
    public static String f226062b = "";

    /* renamed from: c, reason: collision with root package name */
    public static long f226063c;

    /* renamed from: a, reason: collision with root package name */
    public static final a0 f226061a = new a0();

    /* renamed from: d, reason: collision with root package name */
    public static final Map f226064d = new HashMap();

    public final String a(int i16, int i17, int i18) {
        String string = UUID.randomUUID().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return i16 + '-' + i17 + '-' + i18 + '-' + i0.r(string, "-", "", false);
    }
}
