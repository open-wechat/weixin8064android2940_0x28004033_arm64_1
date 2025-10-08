package s82;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.trtc.TRTCCloud;
import com.tencent.trtc.TXChorusMusicPlayer;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;

/* loaded from: classes14.dex */
public final class z implements p82.b {

    /* renamed from: a, reason: collision with root package name */
    public final p82.d f353818a;

    /* renamed from: b, reason: collision with root package name */
    public final TXChorusMusicPlayer.TXChorusRole f353819b;

    /* renamed from: c, reason: collision with root package name */
    public ae2.q f353820c;

    /* renamed from: d, reason: collision with root package name */
    public String f353821d;

    /* renamed from: e, reason: collision with root package name */
    public p82.c f353822e;

    /* renamed from: f, reason: collision with root package name */
    public y82.c f353823f;

    /* renamed from: g, reason: collision with root package name */
    public long f353824g;

    /* renamed from: h, reason: collision with root package name */
    public long f353825h;

    /* renamed from: i, reason: collision with root package name */
    public q2 f353826i;

    /* renamed from: j, reason: collision with root package name */
    public long f353827j;

    /* renamed from: k, reason: collision with root package name */
    public final q82.c f353828k;

    public z(TRTCCloud trtcCloud, p82.d service, TXChorusMusicPlayer.TXChorusRole tXChorusRole) {
        kotlin.jvm.internal.o.g(trtcCloud, "trtcCloud");
        kotlin.jvm.internal.o.g(service, "service");
        this.f353818a = service;
        this.f353819b = tXChorusRole;
        this.f353821d = "LiveKTVSingEngine";
        int i16 = tXChorusRole == null ? -1 : w.f353813a[tXChorusRole.ordinal()];
        q82.c oVar = (i16 == 1 || i16 == 2 || i16 == 3) ? new q82.o(trtcCloud, service, tXChorusRole) : new q82.l(trtcCloud, service);
        this.f353828k = oVar;
        v vVar = ((u) service).f353799a;
        float fIntValue = ((Number) ((g3) ((ae2.e) vVar.f353801e.a(ae2.e.class)).f2601i).getValue()).intValue();
        oVar.a(fIntValue / 12.0f);
        y82.c cVar = this.f353823f;
        if (cVar != null) {
            cVar.setKeyShift((int) fIntValue);
        }
        int iIntValue = ((Number) ((g3) ((ae2.e) vVar.f353801e.a(ae2.e.class)).f2606q).getValue()).intValue();
        double d16 = (iIntValue == 2 || iIntValue == 4) ? 1.0d : 0.8d;
        y82.c cVar2 = this.f353823f;
        if (cVar2 != null) {
            cVar2.b(d16);
        }
    }

    public static final void a(z zVar) {
        String str = zVar.f353821d;
        StringBuilder sb6 = new StringBuilder("checkStartTimer bgmTimerJob: ");
        q2 q2Var = zVar.f353826i;
        sb6.append(q2Var != null ? Boolean.valueOf(((kotlinx.coroutines.a) q2Var).a()) : null);
        m2.j(str, sb6.toString(), null);
        q2 q2Var2 = zVar.f353826i;
        if (q2Var2 != null) {
            o2.a(q2Var2, null, 1, null);
        }
        x0 x0Var = ((u) zVar.f353818a).f353799a.f353803g;
        o0 o0Var = p1.f293214a;
        zVar.f353826i = kotlinx.coroutines.l.d(x0Var, b0.f293133a, null, new x(zVar, null), 2, null);
    }

    public boolean b() {
        return this.f353828k.isPlaying();
    }

    public final void c(long j16) {
        this.f353824g = System.currentTimeMillis();
        this.f353825h = j16;
        m2.j(this.f353821d, "setInitTimeStamp initOffsetTime: " + j16, null);
    }
}
