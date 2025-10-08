package s85;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.voipmp.v2.sensor.VoIPMPSystemStatusController$screenStateReceiver$2$1;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;

/* loaded from: classes13.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f353910d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p0 f353911e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(p0 p0Var, Continuation continuation) {
        super(2, continuation);
        this.f353911e = p0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(this.f353911e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IllegalStateException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f353910d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m2.j("MicroMsg.VoIPMP.CoreV2", "before call end to release flutter use ref: " + this.f353911e.f353959s, null);
            if (this.f353911e.f353959s.get() > 1) {
                this.f353911e.f353959s.decrementAndGet();
                m2.j("MicroMsg.VoIPMP.CoreV2", "after call end to release flutter use ref: " + this.f353911e.f353959s, null);
                return oh5.f0.f319900a;
            }
            fd4.e.f227951a.a();
            if (this.f353911e.g()) {
                fd4.f.f227957a.d();
            }
            ((s95.o) bv4.n0.c(s95.o.class)).stopContinuousTask();
            z75.c.f442578a.b();
            p0 p0Var = this.f353911e;
            de4.t tVar = p0Var.f353942b;
            if (!(tVar == de4.t.MP_ROOM_TYPE_MULTI_TALK || tVar == de4.t.MP_ROOM_TYPE_TRANS_MUTLTI)) {
                m2.j("MicroMsg.VoIPMP.CoreV2", "playEndSound() called", null);
                p95.g gVar = p0Var.f353955o;
                gVar.getClass();
                ((rd5.t0) rd5.t0.f344539d).g(new p95.f(gVar));
            }
            t85.t tVar2 = this.f353911e.f353946f;
            t85.c0 c0VarD = tVar2.d();
            c0VarD.getClass();
            bv4.m mVarC = bv4.n0.c(jt.s0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            jt.s0.kg((jt.s0) mVarC, 0, null, 2, null);
            ((jk.g) ((jt.s0) bv4.n0.c(jt.s0.class))).cb(c0VarD.f362396b);
            ((jk.g) ((jt.s0) bv4.n0.c(jt.s0.class))).release();
            t85.v vVar = (t85.v) ((oh5.n) tVar2.f362414d).getValue();
            ho4.j0 j0Var = vVar.f362418a;
            if (j0Var != null) {
                ((ho4.k0) bv4.n0.c(ho4.k0.class)).nh(j0Var);
            }
            vVar.f362418a = null;
            t85.y yVar = (t85.y) tVar2.b();
            yVar.getClass();
            m2.j("MicroMsg.AudioPlayerImpl", "release: ", null);
            com.tencent.mm.plugin.voip.model.e eVar = yVar.f362428a;
            if (eVar != null) {
                eVar.e();
            }
            com.tencent.mm.plugin.voip.model.e eVar2 = yVar.f362428a;
            if (eVar2 != null) {
                eVar2.f();
            }
            yVar.f362428a = null;
            ((t85.k) tVar2.c()).a();
            m2.j("MicroMsg.VoIPMP.VoIPMPAudioController", "krxkli - release", null);
            q95.e eVar3 = this.f353911e.f353950j;
            if (eVar3 != null) {
                eVar3.a();
            }
            p0 p0Var2 = this.f353911e;
            p0Var2.f353950j = null;
            p0Var2.f353949i.f();
            v85.f fVar = this.f353911e.f353956p;
            fVar.f380257i.disable();
            fVar.f380255g.unregisterContentObserver(fVar.f380256h);
            m2.j("MicroMsg.VoIPMPDeviceController", "device controller stopped", null);
            z85.b.f442850a.a();
            this.f353911e.f353948h.e();
            x85.h.b(this.f353911e.f353954n, false, 1, null);
            ((s95.o) bv4.n0.c(s95.o.class)).Lc();
            s95.o oVar = (s95.o) bv4.n0.c(s95.o.class);
            this.f353910d = 1;
            if (oVar.O3(this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        q95.l lVar = this.f353911e.f353951k;
        lVar.getClass();
        m2.j("MicroMsg.VoIPMPSystemStatusController", "unregisterScreenBroadcastReceiver: ", null);
        if (lVar.f334022a) {
            lVar.f334022a = false;
            a3.f181960a.unregisterReceiver((VoIPMPSystemStatusController$screenStateReceiver$2$1) ((oh5.n) lVar.f334023b).getValue());
        }
        this.f353911e.f353959s.set(0);
        q2 q2Var = this.f353911e.f353960t;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        p0 p0Var3 = this.f353911e;
        p0Var3.f353945e = null;
        p0Var3.G = null;
        p0Var3.H = false;
        m2.j("MicroMsg.VoIPMP.CoreV2", "after call end to release flutter use ref: " + this.f353911e.f353959s, null);
        return oh5.f0.f319900a;
    }
}
