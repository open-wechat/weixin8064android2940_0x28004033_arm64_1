package com.tencent.mm.plugin.finder.feed.model;

import wq4.mo3;

/* loaded from: classes2.dex */
public final class e8 implements g32.l3 {

    /* renamed from: a, reason: collision with root package name */
    public final pj0.b f101972a;

    /* renamed from: b, reason: collision with root package name */
    public final pj0.r f101973b;

    public e8(pj0.b bVar, pj0.r task) {
        kotlin.jvm.internal.o.g(task, "task");
        this.f101972a = bVar;
        this.f101973b = task;
    }

    @Override // g32.l3
    public boolean a(int i16, int i17, String str, mo3 resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        pj0.b bVar = this.f101972a;
        if (bVar == null) {
            return false;
        }
        int iA = bVar.a();
        pj0.r rVar = this.f101973b;
        if (iA == rVar.f327763h) {
            return false;
        }
        rVar.b(pj0.u.f327774f);
        com.tencent.mm.sdk.platformtools.m2.s("CgiConsumeCallback", "[isFetchConsume] executorToken=" + bVar.a() + " taskToken=" + rVar.f327763h, null);
        return true;
    }
}
