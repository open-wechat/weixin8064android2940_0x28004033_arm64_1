package com.tencent.mm.sdk.platformtools;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import java.util.LinkedHashSet;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes11.dex */
public final class z7 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ Context f182647d;

    /* renamed from: e */
    public final /* synthetic */ kotlinx.coroutines.q f182648e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z7(Context context, kotlinx.coroutines.q qVar, Continuation continuation) {
        super(2, continuation);
        this.f182647d = context;
        this.f182648e = qVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z7(this.f182647d, this.f182648e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        z7 z7Var = (z7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        z7Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Object systemService = this.f182647d.getSystemService("connectivity");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        w7 w7Var = new w7(this.f182647d, new y7(linkedHashSet), null, 4, null);
        boolean z16 = x8.f182599a;
        w7Var.f182569c = new x7(System.currentTimeMillis(), linkedHashSet, connectivityManager, w7Var, this.f182648e);
        connectivityManager.requestNetwork(new NetworkRequest.Builder().addCapability(12).addTransportType(0).build(), w7Var, 200);
        return oh5.f0.f319900a;
    }
}
