package com.tencent.mm.ui.report;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.q;

/* loaded from: classes15.dex */
public final class k0 extends q implements di5.a {
    public final /* synthetic */ l C;
    public final /* synthetic */ k D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(l lVar, k kVar) {
        super(0);
        this.C = lVar;
        this.D = kVar;
    }

    @Override // di5.a
    public Object invoke() {
        oh5.f0 f0Var;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) y.f196551c;
        l lVar = this.C;
        di5.l lVar2 = (di5.l) concurrentHashMap.get(lVar);
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (lVar2 != null) {
            lVar2.invoke(this.D);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.e("MicroMsg.File.FilePreviewReporter", "report type: " + lVar + " not found", null);
        }
        return f0Var2;
    }
}
