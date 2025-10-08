package com.tencent.mm.plugin.magicbrush.fs;

import bv4.n0;
import com.tencent.mm.plugin.magicbrush.i5;
import com.tencent.mm.plugin.magicbrush.v3;

/* loaded from: classes8.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f139236d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(String str) {
        super(0);
        this.f139236d = str;
    }

    @Override // di5.a
    public Object invoke() {
        v3 v3Var = (v3) n0.c(v3.class);
        String instanceName = this.f139236d;
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        return Long.valueOf(((i5) v3Var).aa(wk5.n0.o0(instanceName, "-", instanceName)).f276214f);
    }
}
