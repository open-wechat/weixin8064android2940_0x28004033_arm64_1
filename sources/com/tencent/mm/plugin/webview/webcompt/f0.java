package com.tencent.mm.plugin.webview.webcompt;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class f0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f177607d;

    public f0(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f0(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return new f0((Continuation) obj2).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f177607d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            h0 h0Var = f1.f177608e;
            this.f177607d = 1;
            if (h0.a(h0Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        l0 l0Var = new l0();
        int i17 = l0Var.f177668e;
        int i18 = l0Var.f177667d;
        if (i17 == -1) {
            h0 h0Var2 = f1.f177608e;
            z zVarB = h0.b(h0Var2);
            String script = h0Var2.i("/wxwebcompt.js", l0Var.f177669f.f177648d);
            zVarB.getClass();
            kotlin.jvm.internal.o.g(script, "script");
            com.tencent.mm.plugin.appbrand.jsruntime.r rVarF0 = zVarB.F0();
            ((com.tencent.mm.plugin.appbrand.jsruntime.n) rVarF0).evaluateJavascript(script, null);
            l0Var.f177668e = ((com.tencent.mm.plugin.appbrand.jsruntime.q) rVarF0).f79117h;
            m2.j("MicroMsg.WebComponent", "preload workerManager#" + i18, null);
        } else {
            h0 h0Var3 = f1.f177608e;
            m2.s("MicroMsg.WebComponent", "preload twice #" + i18, null);
        }
        f1.f177618o.offerFirst(l0Var);
        return oh5.f0.f319900a;
    }
}
