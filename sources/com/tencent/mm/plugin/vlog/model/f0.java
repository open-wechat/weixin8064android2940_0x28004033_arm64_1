package com.tencent.mm.plugin.vlog.model;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.c40;

/* loaded from: classes13.dex */
public interface f0 {
    static float a(f0 f0Var, c40 compositionInfo, boolean z16, di5.l callback, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: export");
        }
        n nVar = (n) f0Var;
        nVar.getClass();
        kotlin.jvm.internal.o.g(compositionInfo, "compositionInfo");
        kotlin.jvm.internal.o.g(callback, "callback");
        nVar.f165616f.f209834b = nVar.c(false);
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        j jVar = new j(callback, nVar, compositionInfo, h0Var);
        h0Var.f292782d = jVar;
        return nVar.d(compositionInfo, jVar);
    }

    static void b(f0 f0Var, di5.a aVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
        }
        if ((i16 & 1) != 0) {
            aVar = null;
        }
        n nVar = (n) f0Var;
        nVar.getClass();
        m2.j("MicroMsg.CompositionExporter", "cancel: ", null);
        nVar.f165624n = true;
        l65.w wVar = nVar.f165623m;
        if (wVar != null) {
            wVar.f296274u = new g(nVar, aVar);
        }
        if (wVar != null) {
            wVar.d();
        }
    }
}
