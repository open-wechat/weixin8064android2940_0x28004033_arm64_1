package com.tencent.mm.plugin.finder.service;

import nt0.y7;
import pp2.ua;

/* loaded from: classes9.dex */
public final class o2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ua f118719d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f118720e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f118721f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y7 f118722g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2(ua uaVar, String str, kotlin.jvm.internal.h0 h0Var, y7 y7Var) {
        super(0);
        this.f118719d = uaVar;
        this.f118720e = str;
        this.f118721f = h0Var;
        this.f118722g = y7Var;
    }

    @Override // di5.a
    public Object invoke() {
        ua uaVar = this.f118719d;
        boolean z16 = uaVar != null ? ((b32.s1) uaVar).f11637x2 : false;
        StringBuilder sb6 = new StringBuilder("[getFinderContact] callback! succ=");
        sb6.append(z16);
        sb6.append(", username=");
        String str = this.f118720e;
        sb6.append(str);
        sb6.append(" talker=");
        sb6.append((String) this.f118721f.f292782d);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.GetContactInterceptor", sb6.toString(), null);
        y7 y7Var = this.f118722g;
        if (y7Var != null) {
            y7Var.a(str, z16);
        }
        return oh5.f0.f319900a;
    }
}
