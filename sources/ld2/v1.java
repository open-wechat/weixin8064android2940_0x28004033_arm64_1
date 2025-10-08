package ld2;

import java.util.Map;

/* loaded from: classes9.dex */
public final class v1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final v1 f297821d = new v1();

    public v1() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Map it = (Map) obj;
        kotlin.jvm.internal.o.g(it, "it");
        l1.f297701a.a(k1.f297693g, it);
        com.tencent.mm.sdk.platformtools.m2.j("LiveKTVResourceUtil", "decodeReportLoad: " + it, null);
        return oh5.f0.f319900a;
    }
}
