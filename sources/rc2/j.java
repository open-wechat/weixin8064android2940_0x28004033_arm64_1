package rc2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.protocal.protobuf.FinderContact;
import dz0.na;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import qb2.nc;
import wq4.gu2;
import wq4.jp1;

/* loaded from: classes.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f344219d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f344220e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderContact f344221f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(m82.h hVar, Continuation continuation, f0 f0Var, FinderContact finderContact) {
        super(2, continuation);
        this.f344219d = hVar;
        this.f344220e = f0Var;
        this.f344221f = finderContact;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f344219d, continuation, this.f344220e, this.f344221f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        j jVar = (j) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        jVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        jp1 jp1Var;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        q12.b bVarV2 = k12.a.v2(k12.b.f285577e, false, 1, null);
        gu2 gu2Var = bVarV2 != null ? (gu2) bVarV2.D0().getCustom(22) : null;
        bv4.m mVarC = bv4.n0.c(na.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        na naVar = (na) mVarC;
        Context context = this.f344220e.f111497e;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        Activity activity = (Activity) context;
        Intent intent = new Intent();
        intent.putExtra("KEY_FINDER_LIVE_NOTICE_IS_FROM_LIVE", true);
        FinderContact finderContact = this.f344221f;
        nc ncVar = nc.f334681a;
        tb2.e eVar = nc.E;
        na.g4(naVar, activity, intent, finderContact, 1012, true, gu2Var, Boolean.valueOf(((eVar == null || (jp1Var = ((zd2.x0) eVar.a(zd2.x0.class)).f444317q) == null) ? 0L : jp1Var.getLong(0)) > 0), null, false, null, y61.h.CTRL_INDEX, null);
        return oh5.f0.f319900a;
    }
}
