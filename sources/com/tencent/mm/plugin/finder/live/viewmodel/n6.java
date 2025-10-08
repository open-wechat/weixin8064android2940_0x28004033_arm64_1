package com.tencent.mm.plugin.finder.live.viewmodel;

import kotlin.Result;
import pp2.qa;

/* loaded from: classes3.dex */
public final class n6 implements pj0.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f110827a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f110828b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ w7 f110829c;

    public n6(kotlinx.coroutines.q qVar, String str, w7 w7Var) {
        this.f110827a = qVar;
        this.f110828b = str;
        this.f110829c = w7Var;
    }

    @Override // pj0.p
    public void a(pj0.d task, pj0.u status) {
        kotlin.jvm.internal.o.g(task, "task");
        kotlin.jvm.internal.o.g(status, "status");
        im2.l0 l0Var = (im2.l0) task;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostUIC", "[dealWithCoverUrl] upload end, resultUrl:" + l0Var.f271001h + ", task.resultThumbUrl:" + l0Var.f271002i, null);
        pj0.u uVar = pj0.u.f327774f;
        kotlinx.coroutines.q qVar = this.f110827a;
        if (status == uVar && !com.tencent.mm.sdk.platformtools.x8.K0(l0Var.f271001h)) {
            String str = l0Var.f271001h;
            String str2 = l0Var.f271002i;
            dm.g gVar = l0Var.f271003m;
            qVar.resumeWith(Result.m311constructorimpl(new c6(str, str2, this.f110828b, gVar != null ? gVar.field_filemd5 : null)));
            return;
        }
        aj0.c cVar = this.f110829c.f111026f;
        boolean z16 = false;
        if (cVar != null && cVar.getLiveRole() == 1) {
            z16 = true;
        }
        if (z16) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa qaVar = (qa) mVarC;
            yc2.a1 a1Var = yc2.a1.f433727e;
            yc2.o3[] o3VarArr = yc2.o3.f434195d;
            qa.wf(qaVar, 4L, String.valueOf(1), null, 4, null);
            yc2.h0 h0Var = (yc2.h0) bv4.n0.c(yc2.h0.class);
            pj0.u uVar2 = pj0.u.f327772d;
            h0Var.getClass();
            yc2.h0.f433913i.N = 3;
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).Cd(yc2.t1.f434528f);
        }
        qVar.resumeWith(Result.m311constructorimpl(null));
    }
}
