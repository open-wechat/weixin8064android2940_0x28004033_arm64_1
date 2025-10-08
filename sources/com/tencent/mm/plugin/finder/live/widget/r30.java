package com.tencent.mm.plugin.finder.live.widget;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class r30 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f112986d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v30 f112987e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r30(v30 v30Var, Continuation continuation) {
        super(2, continuation);
        this.f112987e = v30Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r30(this.f112987e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r30) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f112986d;
        v30 v30Var = this.f112987e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.q2 q2Var = v30Var.K;
            if (q2Var != null) {
                this.f112986d = 1;
                if (kotlinx.coroutines.u2.d(q2Var, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (v30Var.G > 0) {
            lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
            oh5.l[] lVarArr = new oh5.l[2];
            lVarArr[0] = new oh5.l("live_like_type", new Integer(v30Var.G > 1 ? 1 : 0));
            lVarArr[1] = new oh5.l("live_like_count", new Integer(v30Var.G));
            ((kq1.a) vVar).hc("finder_live_room_like_longpress", v30Var.f113378t, ph5.c1.j(lVarArr), 25561);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(v30Var.f113376r, "reportSdk like count: " + v30Var.G + ' ', null);
        }
        v30Var.G = 0;
        com.tencent.mm.plugin.finder.live.plugin.i iVar = v30Var.f113375q;
        v30Var.f3734d.post(new k30(v30Var, ((zd2.v0) iVar.P0(zd2.v0.class)).f444259z1));
        qb2.rc.b(qb2.rc.f334874a, v30Var.f113374p, ((zd2.x0) iVar.P0(zd2.x0.class)).f444317q.getLong(0), qb2.qc.f334831e, false, 8, null);
        return oh5.f0.f319900a;
    }
}
