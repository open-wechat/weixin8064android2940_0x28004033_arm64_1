package lb1;

import com.tencent.mm.sdk.platformtools.r4;
import java.util.HashMap;

/* loaded from: classes8.dex */
public final class l2 {

    /* renamed from: a */
    public static final l2 f297218a = new l2();

    /* renamed from: b */
    public static final HashMap f297219b = new HashMap();

    /* renamed from: c */
    public static final oh5.g f297220c = oh5.h.a(k2.f297200d);

    public final synchronized j2 a(String appId) {
        kotlin.jvm.internal.o.g(appId, "appId");
        return (j2) f297219b.get(appId);
    }

    public final synchronized void b(String appId) {
        kotlin.jvm.internal.o.g(appId, "appId");
        Object value = ((oh5.n) f297220c).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        String string = ((r4) value).getString(appId, "");
        if (string == null) {
            string = "{}";
        }
        if (string.length() > 0) {
            f297219b.put(appId, new j2(string));
        }
    }

    public final synchronized void c(String appId) {
        kotlin.jvm.internal.o.g(appId, "appId");
        j2 j2VarA = a(appId);
        if (j2VarA != null) {
            Object value = ((oh5.n) f297220c).getValue();
            kotlin.jvm.internal.o.f(value, "getValue(...)");
            ((r4) value).putString(appId, j2VarA.toString());
        }
    }

    public final synchronized void d(String appId) {
        kotlin.jvm.internal.o.g(appId, "appId");
        j2 j2VarA = a(appId);
        if (j2VarA != null) {
            j2VarA.toString();
        }
        f297219b.remove(appId);
        Object value = ((oh5.n) f297220c).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((r4) value).remove(appId);
    }
}
