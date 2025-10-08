package com.tencent.luggage.sdk.processes;

import com.tencent.mm.ipcinvoker.s0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class f implements s0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f29153a;

    public f(h hVar) {
        this.f29153a = hVar;
    }

    @Override // com.tencent.mm.ipcinvoker.s0
    public final void a() {
        h hVar = this.f29153a;
        boolean zL = hVar.l();
        if (zL) {
            hVar.a();
        }
        hVar.f29157b.set(false);
        m2.j("Luggage.LuggageMiniProgramProcess", "[%s] died, isAliveBefore[%b]", hVar.i(), Boolean.valueOf(zL));
    }
}
