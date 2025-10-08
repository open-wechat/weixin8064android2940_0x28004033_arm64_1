package br;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import nt0.kc;
import oh5.f0;
import rg0.j1;

/* loaded from: classes.dex */
public final class w extends vh5.l implements di5.p {
    public w(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        w wVar = new w((Continuation) obj2);
        f0 f0Var = f0.f319900a;
        wVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        if (j1.b().u()) {
            long jC = kc.c();
            j1.u().d().x(y2.USERINFO_AUTH_EX_DEVICE_TIMESTAMP_LONG, new Long(jC));
            m2.j("MicroMsg.StatusNotifyFeatureService", "setExDeviceLoginTime " + jC, null);
        }
        return f0.f319900a;
    }
}
