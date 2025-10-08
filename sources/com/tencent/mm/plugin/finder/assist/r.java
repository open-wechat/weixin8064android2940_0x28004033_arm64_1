package com.tencent.mm.plugin.finder.assist;

import android.content.Context;
import wq4.al2;

/* loaded from: classes2.dex */
public final class r implements pp2.r9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j0 f97022a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f97023b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ al2 f97024c;

    public r(j0 j0Var, Context context, al2 al2Var) {
        this.f97022a = j0Var;
        this.f97023b = context;
        this.f97024c = al2Var;
    }

    @Override // pp2.r9
    public void a(String sessionId, boolean z16, int i16, int i17, String str) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        ah0.v.V(new q(this.f97022a, this.f97023b, i16, i17, str, sessionId, this.f97024c, z16));
    }
}
