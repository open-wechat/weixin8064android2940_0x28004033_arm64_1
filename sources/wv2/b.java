package wv2;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public abstract class b {
    public static final void a(String appId, long j16, int i16, int i17, int i18, String str) {
        o.g(appId, "appId");
        vd0.b bVar = new vd0.b(appId, 0L, j16, i16, i17, i18, 0, 0, str, 194, null);
        m2.j("Report20267", "reportInfo = " + bVar, null);
        g0.INSTANCE.c(20267, bVar.f380948a, Integer.valueOf(bVar.f380954g), Integer.valueOf(bVar.f380955h), Integer.valueOf(xd0.a.a(a3.f181960a)), 0, null, 60, Long.valueOf(bVar.f380949b), Long.valueOf(bVar.f380950c), Integer.valueOf(bVar.f380951d), Integer.valueOf(bVar.f380953f), Integer.valueOf(bVar.f380952e), null, null, null, null, null, null, null, null, null, null, null, null, null, xd0.a.d(bVar.f380956i), null);
    }

    public static final void b(String appId, long j16, int i16, int i17, int i18, String str, int i19, int i26) {
        o.g(appId, "appId");
        vd0.b bVar = new vd0.b(appId, 0L, j16, i16, i17, i18, i26, i19, str, 2, null);
        m2.j("Report20267", "reportInfo = " + bVar, null);
        g0.INSTANCE.c(20267, bVar.f380948a, Integer.valueOf(bVar.f380954g), Integer.valueOf(bVar.f380955h), Integer.valueOf(xd0.a.a(a3.f181960a)), 0, null, 60, Long.valueOf(bVar.f380949b), Long.valueOf(bVar.f380950c), Integer.valueOf(bVar.f380951d), Integer.valueOf(bVar.f380953f), Integer.valueOf(bVar.f380952e), null, null, null, null, null, null, null, null, null, null, null, null, null, xd0.a.d(bVar.f380956i), null);
    }

    public static final void c(vd0.b info) {
        o.g(info, "info");
        m2.j("Report20267", "reportInfo = " + info, null);
        g0.INSTANCE.c(20267, info.f380948a, Integer.valueOf(info.f380954g), Integer.valueOf(info.f380955h), Integer.valueOf(xd0.a.a(a3.f181960a)), 0, null, 60, Long.valueOf(info.f380949b), Long.valueOf(info.f380950c), Integer.valueOf(info.f380951d), Integer.valueOf(info.f380953f), Integer.valueOf(info.f380952e), null, null, null, null, null, null, null, null, null, null, null, null, null, xd0.a.d(info.f380956i), null);
    }
}
