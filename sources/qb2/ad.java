package qb2;

import java.util.Map;

/* loaded from: classes3.dex */
public final class ad {

    /* renamed from: a, reason: collision with root package name */
    public static final ad f334168a = new ad();

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f334169b = oh5.h.a(zc.f335196d);

    public final long a(String anchorUserName) {
        kotlin.jvm.internal.o.g(anchorUserName, "anchorUserName");
        long jI1 = com.tencent.mm.sdk.platformtools.x8.i1();
        Long l16 = (Long) ((Map) ((oh5.n) f334169b).getValue()).get(anchorUserName);
        return jI1 - (l16 != null ? l16.longValue() : jI1);
    }
}
