package com.tencent.mm.plugin.appbrand;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public final class r1 implements com.tencent.mm.ipcinvoker.s0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f82664a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f82665b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f82666c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j11.v0 f82667d;

    public r1(String str, int i16, AtomicBoolean atomicBoolean, j11.v0 v0Var) {
        this.f82664a = str;
        this.f82665b = i16;
        this.f82666c = atomicBoolean;
        this.f82667d = v0Var;
    }

    @Override // com.tencent.mm.ipcinvoker.s0
    public void a() {
        j11.v0 v0Var;
        StringBuilder sb6 = new StringBuilder("bindRemoteService onRemoteProcessDied(");
        String str = this.f82664a;
        sb6.append(str);
        sb6.append("), id:");
        sb6.append(this.f82665b);
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandPreRenderColdStartService", sb6.toString(), null);
        if (!this.f82666c.getAndSet(true) && (v0Var = this.f82667d) != null) {
            j11.v0.b(v0Var, -5, null, 2, null);
        }
        com.tencent.mm.ipcinvoker.d0.i(str, this);
    }
}
