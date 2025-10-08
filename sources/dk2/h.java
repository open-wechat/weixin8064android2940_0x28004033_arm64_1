package dk2;

import ah0.v;
import bv4.n0;
import com.tencent.mm.feature.finder.live.o4;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.r;
import kotlinx.coroutines.x0;
import md2.j4;
import oh5.f0;
import v52.y4;
import wq4.a21;
import wq4.jp1;
import wq4.tg1;
import xj2.n2;
import zb5.i0;

/* loaded from: classes3.dex */
public final class h extends vh5.l implements p {

    /* renamed from: d */
    public boolean f212113d;

    /* renamed from: e */
    public int f212114e;

    /* renamed from: f */
    public final /* synthetic */ j f212115f;

    /* renamed from: g */
    public final /* synthetic */ int f212116g;

    /* renamed from: h */
    public final /* synthetic */ long f212117h;

    /* renamed from: i */
    public final /* synthetic */ f f212118i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(j jVar, int i16, long j16, f fVar, Continuation continuation) {
        super(2, continuation);
        this.f212115f = jVar;
        this.f212116g = i16;
        this.f212117h = j16;
        this.f212118i = fVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f212115f, this.f212116g, this.f212117h, this.f212118i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        a21 a21Var;
        Object objI;
        boolean zYa;
        boolean z16;
        jp1 jp1Var;
        a21 a21Var2;
        a21 a21Var3;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f212114e;
        f0 f0Var = f0.f319900a;
        f fVar = this.f212118i;
        j jVar = this.f212115f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            s00.x0 x0Var = (s00.x0) n0.c(s00.x0.class);
            long jB3 = jVar.B3();
            xb5.d dVar = xb5.d.f422270e;
            this.f212114e = 1;
            v4 v4Var = (v4) x0Var;
            v4Var.getClass();
            m2.j("MicroMsg.FinderLiveFeatureService", "requestLiveInfo liveId " + v.t(jB3) + ",scene:4", null);
            if (jB3 == 0) {
                objI = null;
            } else {
                oh5.o oVar = (oh5.o) v4Var.f63092g.get(new Long(jB3));
                if (((oVar == null || (a21Var = (a21) oVar.f319917f) == null) ? null : (jp1) a21Var.getCustom(1)) != null) {
                    tg1 tg1Var = new tg1();
                    tg1Var.set(0, Long.valueOf(((Number) oVar.f319916e).longValue()));
                    tg1Var.set(1, (a21) oVar.f319917f);
                    objI = tg1Var;
                } else {
                    r rVar = new r(uh5.f.b(this), 1);
                    rVar.j();
                    bv4.m mVarC = n0.c(s00.x0.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    s00.x0.g9((s00.x0) mVarC, jB3, true, null, new o4(jB3, v4Var, 4, rVar), 4, null, null, null, 224, null);
                    objI = rVar.i();
                }
            }
            if (objI == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    if (i16 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    ((n2) fVar).a(false);
                    return f0Var;
                }
                z16 = this.f212113d;
                ResultKt.throwOnFailure(obj);
                zYa = z16;
                ((n2) fVar).a(zYa);
                return f0Var;
            }
            ResultKt.throwOnFailure(obj);
            objI = obj;
        }
        tg1 tg1Var2 = (tg1) objI;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j16 = jCurrentTimeMillis - (tg1Var2 != null ? tg1Var2.getLong(0) : jCurrentTimeMillis);
        StringBuilder sb6 = new StringBuilder("ReplayTransition1.1:checkReplayStatus liveId:");
        sb6.append(jVar.B3());
        sb6.append(",defaultRefreshDuration:");
        int i17 = this.f212116g;
        sb6.append(i17);
        sb6.append(", curTime:");
        sb6.append(jCurrentTimeMillis);
        sb6.append(", updateTime:");
        sb6.append(tg1Var2 != null ? new Long(tg1Var2.getLong(0)) : null);
        sb6.append(", passTime:");
        sb6.append(j16);
        sb6.append(", resp interval:");
        sb6.append((tg1Var2 == null || (a21Var3 = (a21) tg1Var2.getCustom(1)) == null) ? null : new Integer(a21Var3.getInteger(3)));
        sb6.append(",new Result is null:");
        sb6.append(((tg1Var2 == null || (a21Var2 = (a21) tg1Var2.getCustom(1)) == null) ? null : (jp1) a21Var2.getCustom(1)) == null);
        m2.j("MMFinder.LiveReplaySlice", sb6.toString(), null);
        if (jVar.B3() == 0) {
            return f0Var;
        }
        if (tg1Var2 == null) {
            m2.j("MMFinder.LiveReplaySlice", "checkReplayStatus result is null!", null);
            this.f212114e = 3;
            if (j1.b(i17, this) == aVar) {
                return aVar;
            }
            ((n2) fVar).a(false);
            return f0Var;
        }
        i0 i0Var = (i0) n0.c(i0.class);
        a21 a21Var4 = (a21) tg1Var2.getCustom(1);
        zYa = ((y4) i0Var).ya(a21Var4 != null ? (jp1) a21Var4.getCustom(1) : null);
        if (zYa) {
            a21 a21Var5 = (a21) tg1Var2.getCustom(1);
            if (a21Var5 != null && (jp1Var = (jp1) a21Var5.getCustom(1)) != null) {
                ((zd2.x0) jVar.business(zd2.x0.class)).X3(jp1Var);
            }
            ((n2) fVar).a(zYa);
            return f0Var;
        }
        long integer = ((((a21) tg1Var2.getCustom(1)) != null ? r2.getInteger(3) : 0L) * 1000) - j16;
        long j17 = this.f212117h;
        if (integer > 0) {
            if (integer < j17) {
                integer = j17;
            }
            j17 = integer;
        } else {
            ((v4) ((s00.x0) n0.c(s00.x0.class))).Te(jVar.B3());
        }
        if (j4.f304079a.E()) {
            m2.j("MMFinder.LiveReplaySlice", "checkReplayStatus delay:" + j17, null);
        }
        this.f212113d = zYa;
        this.f212114e = 2;
        if (j1.b(j17, this) == aVar) {
            return aVar;
        }
        z16 = zYa;
        zYa = z16;
        ((n2) fVar).a(zYa);
        return f0Var;
    }
}
