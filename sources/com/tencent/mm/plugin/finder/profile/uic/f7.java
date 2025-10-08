package com.tencent.mm.plugin.finder.profile.uic;

import android.content.res.Resources;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import wq4.al2;
import wq4.rq0;
import wq4.vs2;
import wq4.ws2;

/* loaded from: classes2.dex */
public final class f7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f116754d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ lb f116755e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(lb lbVar, Continuation continuation) {
        super(2, continuation);
        this.f116755e = lbVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f7(this.f116755e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException, Resources.NotFoundException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f116754d;
        lb lbVar = this.f116755e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            vs2 vs2Var = new vs2();
            vs2Var.f412782d = lbVar.getUsername();
            g32.i4 i4Var = g32.i4.f235504a;
            rq0 rq0VarB = i4Var.b(9037, lbVar.getContextObj());
            vs2Var.f412783e = rq0VarB;
            al2 contextObj = lbVar.getContextObj();
            rq0VarB.set(1, Integer.valueOf(contextObj != null ? contextObj.getInteger(7) : 0));
            long longExtra = i4Var.p() ? lbVar.getIntent().getLongExtra("finder_from_feed_id", 0L) : 0L;
            rq0 rq0Var = vs2Var.f412783e;
            i4Var.h(rq0Var, ph5.b0.c(new oh5.l(new Integer(rq0Var != null ? rq0Var.getInteger(1) : 0), new Long(longExtra))), lbVar.getContextObj());
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileHeaderUIC", "doSceneForUserInfo param, username: " + vs2Var.f412782d, null);
            com.tencent.mm.modelbase.i iVarB = vs2Var.b();
            this.f116754d = 1;
            obj = ch0.h.b(iVarB, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        com.tencent.mm.protobuf.f resp = ((com.tencent.mm.modelbase.f) obj).f66523d;
        kotlin.jvm.internal.o.f(resp, "resp");
        lbVar.u4((ws2) resp, true);
        return oh5.f0.f319900a;
    }
}
