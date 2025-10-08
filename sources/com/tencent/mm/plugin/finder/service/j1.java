package com.tencent.mm.plugin.finder.service;

import pp2.h5;
import pp2.ua;

/* loaded from: classes9.dex */
public final class j1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h5 f118641d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(h5 h5Var) {
        super(1);
        this.f118641d = h5Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ua it = (ua) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f118641d.onDone(ph5.b0.c(it));
        return oh5.f0.f319900a;
    }
}
