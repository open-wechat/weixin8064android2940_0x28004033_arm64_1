package com.tencent.mm.plugin.game.luggage;

import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes6.dex */
public abstract class i0 {

    /* renamed from: a, reason: collision with root package name */
    public static final AtomicInteger f131152a = new AtomicInteger(0);

    public static void a() {
        int iDecrementAndGet = f131152a.decrementAndGet();
        m2.j("MicroMsg.LuggageGameWebViewActivityStack", "remove count = " + iDecrementAndGet, null);
        if (iDecrementAndGet <= 0) {
            if (qv2.j.d() != null) {
                qv2.j jVarD = qv2.j.d();
                jVarD.getClass();
                m2.j("MicroMsg.GameJsCore", "stop", null);
                jVarD.f340484h = qv2.i.stopped;
                jVarD.f340482f.a(new qv2.f(jVarD, "onStop"));
                e4 e4Var = new e4(new qv2.d(jVarD), false);
                jVarD.f340485i = e4Var;
                e4Var.c(300000L, 300000L);
            }
            String str = cm4.h.f25326a;
            m2.j("MicroMsg.GameJsServerCommLibPkg", "load", null);
        }
    }
}
