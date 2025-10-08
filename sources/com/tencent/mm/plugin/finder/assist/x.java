package com.tencent.mm.plugin.finder.assist;

import android.content.Context;
import wq4.al2;

/* loaded from: classes2.dex */
public final class x implements pp2.r9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j0 f97165a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f97166b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ al2 f97167c;

    public x(j0 j0Var, Context context, al2 al2Var) {
        this.f97165a = j0Var;
        this.f97166b = context;
        this.f97167c = al2Var;
    }

    @Override // pp2.r9
    public void a(String sessionId, boolean z16, int i16, int i17, String str) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        ah0.v.V(new w(this.f97165a, this.f97166b, i16, i17, str, sessionId, this.f97167c, z16));
    }
}
