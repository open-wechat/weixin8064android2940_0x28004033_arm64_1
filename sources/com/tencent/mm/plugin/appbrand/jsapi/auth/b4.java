package com.tencent.mm.plugin.appbrand.jsapi.auth;

import java.util.ArrayList;
import kotlin.Result;
import wq4.is3;

/* loaded from: classes8.dex */
public final class b4 implements kb1.y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c4 f74951a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f74952b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f74953c;

    public b4(c4 c4Var, kotlinx.coroutines.q qVar, kotlin.jvm.internal.f0 f0Var) {
        this.f74951a = c4Var;
        this.f74952b = qVar;
        this.f74953c = f0Var;
    }

    @Override // kb1.y
    public void a(int i16, ArrayList resultData, int i17, boolean z16) {
        kotlin.jvm.internal.o.g(resultData, "resultData");
        kotlinx.coroutines.q qVar = this.f74952b;
        c4 c4Var = this.f74951a;
        if (i16 != 1 && i16 != 2) {
            qVar.resumeWith(Result.m311constructorimpl(new l3(c4Var.f75074d, "fail auth cancel", f51.f.f225955j, null, 8, null)));
            return;
        }
        if (resultData.isEmpty()) {
            qVar.resumeWith(Result.m311constructorimpl(new l3(c4Var.f75074d, null, f51.f.f225949d, null, 10, null)));
            return;
        }
        is3 is3VarA = c4Var.f75074d.a(true);
        is3VarA.f401845f = (String) ph5.n0.V(resultData);
        is3VarA.f401846g = i16;
        is3VarA.f401849m = i17;
        is3VarA.f401851o = this.f74953c.f292775d;
        is3VarA.f401852p = z16;
        if (2 == i16) {
            kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), kotlinx.coroutines.p1.f293216c, null, new a4(c4Var, is3VarA, null), 2, null);
            qVar.resumeWith(Result.m311constructorimpl(new l3(c4Var.f75074d, "fail auth deny", f51.f.f225954i, null, 8, null)));
        } else {
            Result.Companion companion = Result.INSTANCE;
            qVar.resumeWith(Result.m311constructorimpl(new q3(c4Var.f75074d, is3VarA)));
        }
    }
}
