package qb2;

import java.util.HashMap;

/* loaded from: classes2.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public static final l f334578a = new l();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f334579b = new HashMap();

    static {
        rh.i.f345935c.c(new k());
    }

    public final void a(String prefix) {
        kotlin.jvm.internal.o.g(prefix, "prefix");
        try {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveActivityDataTransaction", prefix.concat(" clear cache feed!"), null);
            f334579b.clear();
        } catch (Exception e16) {
            j42.c.a(e16, "FinderLiveActivityDataTransaction-".concat(prefix));
        }
    }
}
