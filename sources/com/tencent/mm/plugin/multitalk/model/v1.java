package com.tencent.mm.plugin.multitalk.model;

import android.graphics.SurfaceTexture;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class v1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y73.h f141384d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(y73.h hVar, Continuation continuation) {
        super(2, continuation);
        this.f141384d = hVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v1(this.f141384d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        f83.j jVar = this.f141384d.f432781g;
        String strS = nt0.w1.s();
        kotlin.jvm.internal.o.f(strS, "getUsernameFromUserInfo(...)");
        jVar.getClass();
        f83.c cVar = jVar.f227369h;
        if (cVar == null) {
            lm0.c cVarB = lm0.b.b(false, 19L);
            jVar.f227367f.add(cVarB);
            f83.c cVar2 = new f83.c(jVar, strS, cVarB);
            jVar.f227369h = cVar2;
            cVar = cVar2;
        }
        lm0.c cVar3 = cVar.f227333b;
        return new oh5.l(cVar3, new SurfaceTexture(cVar3.f298746e));
    }
}
