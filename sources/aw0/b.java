package aw0;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public abstract class b {
    public static void a(t2 t2Var, int i16) {
        long j16;
        if (t2Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AtomStatUtil", "report moov location, but video info is null.", null);
            return;
        }
        boolean z16 = x8.f182599a;
        SystemClock.elapsedRealtime();
        int i17 = 0;
        String strCb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(null, v55.w.f378991s, t2Var.d(), false);
        if (ez0.c.a(strCb)) {
            ez0.b bVar = new ez0.b();
            long jA = bVar.a(strCb);
            ez0.a aVar = bVar.f224635c;
            i17 = 1;
            j16 = aVar != null ? aVar.f224632d : 0L;
            j = jA;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AtomStatUtil", "download video finish, but it is not mp4 file.", null);
            j16 = 0;
        }
        String str = t2Var.f9965c + ";" + t2.c(t2Var.g()) + ";" + t2Var.f9969f + ";" + i17 + ";" + j + ";" + j16 + ";" + i16;
        SystemClock.elapsedRealtime();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11098, 8000, str);
    }
}
