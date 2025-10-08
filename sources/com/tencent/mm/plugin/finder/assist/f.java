package com.tencent.mm.plugin.finder.assist;

import android.content.Context;
import wq4.al2;

/* loaded from: classes2.dex */
public final class f implements pp2.r9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j0 f96660a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f96661b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ al2 f96662c;

    public f(j0 j0Var, Context context, al2 al2Var) {
        this.f96660a = j0Var;
        this.f96661b = context;
        this.f96662c = al2Var;
    }

    @Override // pp2.r9
    public void a(String sessionId, boolean z16, int i16, int i17, String str) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        ah0.v.V(new e(this.f96660a, this.f96661b, i16, i17, str, sessionId, this.f96662c, z16));
    }
}
