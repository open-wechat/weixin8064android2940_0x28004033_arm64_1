package com.tencent.mm.plugin.multitalk.model;

import java.nio.ByteBuffer;

/* loaded from: classes13.dex */
public final class z2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.q f141407d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b3 f141408e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2(di5.q qVar, b3 b3Var) {
        super(1);
        this.f141407d = qVar;
        this.f141408e = b3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ByteBuffer it = (ByteBuffer) obj;
        kotlin.jvm.internal.o.g(it, "it");
        b3 b3Var = this.f141408e;
        this.f141407d.invoke(it, Integer.valueOf(b3Var.f141093g), Integer.valueOf(b3Var.f141094h));
        return oh5.f0.f319900a;
    }
}
