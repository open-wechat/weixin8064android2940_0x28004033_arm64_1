package com.tencent.mm.plugin.emoji.model;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.r4;
import kotlin.Result;
import kotlin.ResultKt;
import rg0.j1;

/* loaded from: classes7.dex */
public final class h implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final /* synthetic */ kotlin.jvm.internal.h0 f92161d;

    /* renamed from: e */
    public final /* synthetic */ du1.w f92162e;

    /* renamed from: f */
    public final /* synthetic */ l f92163f;

    /* renamed from: g */
    public final /* synthetic */ String f92164g;

    /* renamed from: h */
    public final /* synthetic */ kotlinx.coroutines.q f92165h;

    public h(kotlin.jvm.internal.h0 h0Var, du1.w wVar, l lVar, String str, kotlinx.coroutines.q qVar) {
        this.f92161d = h0Var;
        this.f92162e = wVar;
        this.f92163f = lVar;
        this.f92164g = str;
        this.f92165h = qVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public final void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        j1.n().f345592b.s(413, (com.tencent.mm.modelbase.u0) this.f92161d.f292782d);
        du1.w wVar = this.f92162e;
        if (kotlin.jvm.internal.o.b(n1Var, wVar)) {
            kotlinx.coroutines.q qVar = this.f92165h;
            String str2 = this.f92164g;
            l lVar = this.f92163f;
            if (i16 != 0 || i17 != 0) {
                m2.j(lVar.f92178c, "removeOne: " + str2 + " fail", null);
                Result.Companion companion = Result.INSTANCE;
                qVar.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(new Exception())));
                return;
            }
            m2.j(lVar.f92178c, "removeOne: " + str2 + " success", null);
            ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
            r4.f().b().S0(wVar.f216157f);
            Result.Companion companion2 = Result.INSTANCE;
            ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(Boolean.TRUE));
        }
    }
}
