package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.protocal.protobuf.FinderObject;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.a21;
import wq4.jp1;
import wq4.uz1;

/* loaded from: classes9.dex */
public final class j3 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f112151d;

    /* renamed from: e */
    public final /* synthetic */ kotlin.jvm.internal.h0 f112152e;

    /* renamed from: f */
    public final /* synthetic */ jp1 f112153f;

    /* renamed from: g */
    public final /* synthetic */ o3 f112154g;

    /* renamed from: h */
    public final /* synthetic */ a21 f112155h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j3(kotlin.jvm.internal.h0 h0Var, jp1 jp1Var, o3 o3Var, a21 a21Var, Continuation continuation) {
        super(2, continuation);
        this.f112152e = h0Var;
        this.f112153f = jp1Var;
        this.f112154g = o3Var;
        this.f112155h = a21Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j3(this.f112152e, this.f112153f, this.f112154g, this.f112155h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uz1 uz1Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f112151d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            pp2.f5 f5Var = (pp2.f5) bv4.n0.c(pp2.f5.class);
            long jLongValue = ((Number) this.f112152e.f292782d).longValue();
            this.f112151d = 1;
            obj = ((dz0.w6) f5Var).hh(jLongValue, null, 0, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        FinderObject finderObject = (FinderObject) obj;
        long j16 = 0;
        long id6 = finderObject != null ? finderObject.getId() : 0L;
        jp1 jp1Var = this.f112153f;
        if (jp1Var != null && (uz1Var = (uz1) jp1Var.getCustom(44)) != null) {
            j16 = uz1Var.getLong(13);
        }
        o3 o3Var = this.f112154g;
        com.tencent.mm.sdk.platformtools.m2.j(o3Var.f112667c, "checkPreloadReplayFeed, replayFeedId:" + ah0.v.t(id6) + ", replay_control_flag:" + j16, null);
        if (finderObject != null) {
            com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
            if (((Number) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.f119208s).getValue()).p()).intValue() == 1 || ah0.v.z(j16, 1L)) {
                ((com.tencent.mm.plugin.finder.service.m2) ((pp2.d6) bv4.n0.c(pp2.d6.class))).da(finderObject, 65, 1);
            }
        }
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
        i3 i3Var = new i3(finderObject, this.f112155h, o3Var, null);
        this.f112151d = 2;
        if (kotlinx.coroutines.l.g(f3Var, i3Var, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
