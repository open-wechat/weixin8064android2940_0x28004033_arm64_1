package com.tencent.mm.plugin.appbrand.appcache;

import android.widget.Toast;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class m6 extends vh5.l implements di5.p {
    public m6(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m6(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        m6 m6Var = new m6((Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        m6Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Toast.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, "TrimAndPrintWxaPkgs Done!", 0).show();
        return oh5.f0.f319900a;
    }
}
