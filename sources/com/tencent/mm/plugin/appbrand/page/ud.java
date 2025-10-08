package com.tencent.mm.plugin.appbrand.page;

import android.os.SystemClock;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class ud extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ p5 f82050d;

    /* renamed from: e */
    public final /* synthetic */ boolean f82051e;

    /* renamed from: f */
    public final /* synthetic */ String f82052f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ud(p5 p5Var, boolean z16, String str, Continuation continuation) {
        super(2, continuation);
        this.f82050d = p5Var;
        this.f82051e = z16;
        this.f82052f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ud(this.f82050d, this.f82051e, this.f82052f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((ud) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        p5 p5Var = this.f82050d;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        SystemClock.elapsedRealtime();
        try {
            return p5Var.a1(this.f82051e);
        } finally {
            p5Var.getAppId();
            SystemClock.elapsedRealtime();
        }
    }
}
