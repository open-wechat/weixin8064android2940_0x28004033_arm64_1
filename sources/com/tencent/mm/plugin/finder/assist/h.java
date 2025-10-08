package com.tencent.mm.plugin.finder.assist;

import android.content.Context;
import wq4.al2;

/* loaded from: classes2.dex */
public final class h implements pp2.r9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j0 f96707a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f96708b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ al2 f96709c;

    public h(j0 j0Var, Context context, al2 al2Var) {
        this.f96707a = j0Var;
        this.f96708b = context;
        this.f96709c = al2Var;
    }

    @Override // pp2.r9
    public void a(String sessionId, boolean z16, int i16, int i17, String str) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        ah0.v.V(new g(this.f96707a, this.f96708b, i16, i17, str, sessionId, this.f96709c, z16));
    }
}
