package com.tencent.mm.plugin.finder.live.plugin;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.protocal.protobuf.FinderContact;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class p1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f107774d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l3 f107775e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.x0 f107776f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(m82.h hVar, Continuation continuation, l3 l3Var, kotlinx.coroutines.x0 x0Var) {
        super(2, continuation);
        this.f107774d = hVar;
        this.f107775e = l3Var;
        this.f107776f = x0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p1(this.f107774d, continuation, this.f107775e, this.f107776f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        p1 p1Var = (p1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        p1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        oh5.f0 f0Var;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        b32.g gVar = b32.h.f11556a;
        l3 l3Var = this.f107775e;
        b32.s1 s1VarB = gVar.b(((zd2.v0) l3Var.S0().a(zd2.v0.class)).f444185n);
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (s1VarB != null) {
            FinderContact finderContactI = b32.d.i(s1VarB);
            String strValueOf = String.valueOf(nt0.kc.c());
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
            yc2.h4 h4Var = yc2.h0.f433913i;
            yc2.i1 i1Var = yc2.i1.f433981n;
            h4Var.getClass();
            h4Var.f433948e0 = i1Var;
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).mc(yc2.t2.f434534f, "", "", strValueOf);
            bv4.m mVarC = bv4.n0.c(dz0.na.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            Context context = l3Var.f3734d.getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
            Intent intent = new Intent();
            intent.putExtra("KEY_FINDER_LIVE_NOTICE_IS_FROM_LIVE", true);
            intent.putExtra("KEY_FINDER_LIVE_NOTICE_SELECT_UNSPECIFIC_NOTICE", true);
            intent.putExtra("KEY_FINDER_LIVE_NOTICE_CREATE_SESSION_ID", strValueOf);
            intent.putExtra("KEY_FINDER_LIVE_NOTICE_CREATE_ENTER_QR_CODE_BACK_PROFILE", true);
            dz0.na.g4((dz0.na) mVarC, (Activity) context, intent, finderContactI, 1012, true, null, null, null, false, null, 992, null);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.LiveAnchorAfterPlugin", "createNotice: finder contact is null, username=" + ((zd2.v0) l3Var.S0().a(zd2.v0.class)).f444185n, null);
        }
        return f0Var2;
    }
}
