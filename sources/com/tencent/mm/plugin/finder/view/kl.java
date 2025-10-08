package com.tencent.mm.plugin.finder.view;

import android.os.Bundle;
import wq4.mj6;

/* loaded from: classes9.dex */
public final class kl implements pp2.m4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bundle f124517a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w2 f124518b;

    public kl(Bundle bundle, w2 w2Var) {
        this.f124517a = bundle;
        this.f124518b = w2Var;
    }

    @Override // pp2.m4
    public void a(Object ret) {
        kotlin.jvm.internal.o.g(ret, "ret");
        if (ret instanceof mj6) {
            ah0.v.V(new jl(this.f124517a, ret, this.f124518b));
        }
    }
}
