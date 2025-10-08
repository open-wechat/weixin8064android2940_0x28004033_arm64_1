package fe2;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public final class i {
    public i(kotlin.jvm.internal.i iVar) {
    }

    public final Map a() {
        ((mz.m) ((nz.q) bv4.n0.c(nz.q.class))).getClass();
        String str = ex1.a.f224471n;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("live_id", ah0.v.t(((yc2.p0) bv4.n0.c(yc2.p0.class)).f434205e));
        linkedHashMap.put("feed_id", ah0.v.t(((yc2.p0) bv4.n0.c(yc2.p0.class)).f434208h));
        linkedHashMap.put("live_start_time", Long.valueOf(((yc2.p0) bv4.n0.c(yc2.p0.class)).f434204d));
        linkedHashMap.put("enter_session_id", Long.valueOf(((yc2.p0) bv4.n0.c(yc2.p0.class)).f434214p));
        linkedHashMap.put("finder_username", ((yc2.p0) bv4.n0.c(yc2.p0.class)).f434206f);
        yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
        long j16 = ((yc2.p0) bv4.n0.c(yc2.p0.class)).f434208h;
        kotlin.jvm.internal.o.d(str);
        linkedHashMap.put("session_buffer", p0Var.sa(j16, str));
        yc2.p0 p0Var2 = (yc2.p0) bv4.n0.c(yc2.p0.class);
        p0Var2.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j17 = p0Var2.f434204d;
        linkedHashMap.put("live_time", Long.valueOf(jCurrentTimeMillis > j17 ? jCurrentTimeMillis - j17 : 0L));
        return linkedHashMap;
    }
}
