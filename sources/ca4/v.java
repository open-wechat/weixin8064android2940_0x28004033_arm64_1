package ca4;

import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public final class v extends zh1.d0 {

    /* renamed from: a, reason: collision with root package name */
    public static final v f21439a = new v();

    /* renamed from: b, reason: collision with root package name */
    public static long f21440b = 0;

    /* renamed from: c, reason: collision with root package name */
    public static long f21441c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static long f21442d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static boolean f21443e = false;

    /* renamed from: f, reason: collision with root package name */
    public static String f21444f = "Unknown";

    @Override // zh1.d0, zh1.c0
    public void C0(BallInfo ballInfo) {
        StringBuilder sb6 = new StringBuilder("onFloatBallDeleteButtonClick scene: ");
        sb6.append(ballInfo != null ? ballInfo.h() : null);
        m2.j("FloatBallInfo", sb6.toString(), null);
    }

    @Override // zh1.d0, zh1.c0
    public void K0(BallInfo ballInfo) {
        StringBuilder sb6 = new StringBuilder("onFloatBallPlayButtonClick scene: ");
        sb6.append(ballInfo != null ? ballInfo.h() : null);
        m2.j("FloatBallInfo", sb6.toString(), null);
    }

    @Override // zh1.d0, zh1.c0
    public void M(BallInfo ballInfo) {
        StringBuilder sb6 = new StringBuilder("onFloatBallInfoExposed scene: ");
        sb6.append(ballInfo != null ? ballInfo.h() : null);
        m2.j("FloatBallInfo", sb6.toString(), null);
    }

    @Override // zh1.d0, zh1.c0
    public void M0(BallInfo ballInfo) {
        if (ballInfo != null && c(ballInfo)) {
            f21442d = System.currentTimeMillis();
            f21444f = "<" + ballInfo.h() + '>';
            f21443e = true;
            m2.j("FloatBallInfo", "onFloatBallInfoAdded scene: ".concat(ballInfo.h()), null);
        }
    }

    @Override // zh1.d0, zh1.c0
    public boolean N0(BallInfo ballInfo) {
        StringBuilder sb6 = new StringBuilder("onAddMessageFloatBall scene: ");
        sb6.append(ballInfo != null ? ballInfo.h() : null);
        m2.j("FloatBallInfo", sb6.toString(), null);
        return false;
    }

    public final boolean c(BallInfo ballInfo) {
        Integer numValueOf = ballInfo != null ? Integer.valueOf(ballInfo.f87634d) : null;
        return ((((((numValueOf != null && numValueOf.intValue() == 9) || (numValueOf != null && numValueOf.intValue() == 35)) || (numValueOf != null && numValueOf.intValue() == 21)) || (numValueOf != null && numValueOf.intValue() == 34)) || (numValueOf != null && numValueOf.intValue() == 24)) || (numValueOf != null && numValueOf.intValue() == 32)) || (numValueOf != null && numValueOf.intValue() == 22);
    }

    public final long d(long j16) {
        if (j16 <= 0) {
            return 0L;
        }
        Map map = n0.f21415a;
        if (!((HashMap) map).containsKey(f21444f)) {
            return 0L;
        }
        kotlin.jvm.internal.o.d(((HashMap) map).get(f21444f));
        return (long) (((Number) r0).longValue() * ((j16 / 1000) / 60));
    }

    @Override // zh1.d0, zh1.c0
    public void k0(BallInfo ballInfo) {
        if (ballInfo == null) {
            return;
        }
        m2.j("FloatBallInfo", "onFloatBallInfoClicked scene: ".concat(ballInfo.h()), null);
    }

    @Override // zh1.d0, zh1.c0
    public void v0(BallInfo ballInfo, BallInfo ballInfo2) {
        StringBuilder sb6 = new StringBuilder("onFloatBallInfoReplaced replacedScene: ");
        sb6.append(ballInfo != null ? ballInfo.h() : null);
        sb6.append(" targetScene: ");
        sb6.append(ballInfo2 != null ? ballInfo2.h() : null);
        m2.j("FloatBallInfo", sb6.toString(), null);
    }

    @Override // zh1.d0, zh1.c0
    public void w0(BallInfo ballInfo) {
        if (ballInfo != null && c(ballInfo)) {
            f21443e = false;
            long jCurrentTimeMillis = System.currentTimeMillis() - f21442d;
            long jD = d(jCurrentTimeMillis);
            if (jD > 0) {
                f21441c += jD;
                f21440b += jCurrentTimeMillis;
            }
            m2.j("FloatBallInfo", "onFloatBallInfoRemoved scene: " + ballInfo.h() + ", duration=" + jCurrentTimeMillis + ", predictTraffic=" + jD, null);
        }
    }
}
