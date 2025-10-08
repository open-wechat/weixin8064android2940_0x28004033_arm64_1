package q40;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.mm_foundation.MMLocationGeoMode;

@cv4.b
/* loaded from: classes10.dex */
public final class g0 extends bv4.w implements r40.c0 {

    /* renamed from: d, reason: collision with root package name */
    public final String f332959d = "MicroMsg.LocationCommonService";

    public final void aa(long j16, di5.l lVar) {
        c0 c0Var = new c0(this, lVar);
        yt4.g0 g0VarAa = ((yt4.e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).aa((int) j16);
        yt4.h0 h0Var = yt4.h0.LOCAION;
        if (g0VarAa == null ? ((yt4.e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).ma(h0Var, c0Var) : ((yt4.e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).ga(h0Var, g0VarAa, c0Var)) {
            return;
        }
        lVar.invoke(Boolean.TRUE);
    }

    public void da(Context context, long j16, MMLocationGeoMode locationGeoMode, di5.l callback) {
        kotlin.jvm.internal.o.g(locationGeoMode, "locationGeoMode");
        kotlin.jvm.internal.o.g(callback, "callback");
        d1 d1Var = new d1(callback);
        if (context == null) {
            m2.e(this.f332959d, "getUserCurrentLocation: failed", null);
            d1Var.a(null);
            return;
        }
        e0 e0Var = new e0(this, j16, locationGeoMode, d1Var);
        if (((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).fa(context, "android.permission.ACCESS_FINE_LOCATION", 155, "", "", new d0(this, j16, e0Var))) {
            aa(j16, e0Var);
        }
    }
}
