package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.ViewGroup;
import com.tencent.mm.ui.MMActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class qe0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f107980d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ef0 f107981e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qe0(ef0 ef0Var, Continuation continuation) {
        super(2, continuation);
        this.f107981e = ef0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new qe0(this.f107981e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((qe0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f107980d;
        if (i16 != 0) {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        this.f107980d = 1;
        ef0 ef0Var = this.f107981e;
        ef0Var.getClass();
        th5.n nVar = new th5.n(uh5.f.b(this));
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveVisitorFansClubPanelPlugin", "haveJoinFansClub", null);
        i62.h hVar = new i62.h(1, com.tencent.mm.protobuf.g.b(((zd2.x0) ef0Var.S0().a(zd2.x0.class)).f444314n), ((zd2.x0) ef0Var.S0().a(zd2.x0.class)).f444317q.getLong(0), ((zd2.x0) ef0Var.S0().a(zd2.x0.class)).f444313m, null);
        ViewGroup viewGroup = ef0Var.f3734d;
        Context context = viewGroup.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        qp2.j.r(hVar, context, null, 0L, 6, null);
        ma5.g gVarJ = hVar.j();
        gVarJ.K(new te0(nVar, ef0Var));
        if (viewGroup.getContext() != null && (viewGroup.getContext() instanceof MMActivity)) {
            Context context2 = viewGroup.getContext();
            kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            gVarJ.m((MMActivity) context2);
        }
        Object objA = nVar.a();
        return objA == aVar ? aVar : objA;
    }
}
