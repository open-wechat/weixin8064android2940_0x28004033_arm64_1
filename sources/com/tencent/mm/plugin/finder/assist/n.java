package com.tencent.mm.plugin.finder.assist;

import android.content.Context;
import wq4.al2;

/* loaded from: classes2.dex */
public final class n implements pp2.r9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j0 f96922a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f96923b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ al2 f96924c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f96925d;

    public n(j0 j0Var, Context context, al2 al2Var, int i16) {
        this.f96922a = j0Var;
        this.f96923b = context;
        this.f96924c = al2Var;
        this.f96925d = i16;
    }

    @Override // pp2.r9
    public void a(String sessionId, boolean z16, int i16, int i17, String str) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        ah0.v.V(new m(this.f96922a, this.f96923b, i16, i17, str, sessionId, this.f96924c, this.f96925d, z16));
    }
}
