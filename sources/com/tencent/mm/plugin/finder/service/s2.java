package com.tencent.mm.plugin.finder.service;

import nt0.y7;
import pp2.ua;

/* loaded from: classes9.dex */
public final class s2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ua f118753d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f118754e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f118755f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y7 f118756g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(ua uaVar, String str, kotlin.jvm.internal.h0 h0Var, y7 y7Var) {
        super(0);
        this.f118753d = uaVar;
        this.f118754e = str;
        this.f118755f = h0Var;
        this.f118756g = y7Var;
    }

    @Override // di5.a
    public Object invoke() {
        ua uaVar = this.f118753d;
        boolean z16 = uaVar != null ? ((b32.s1) uaVar).f11637x2 : false;
        StringBuilder sb6 = new StringBuilder("[getFinderMsgAliasContact] callback! succ=");
        sb6.append(z16);
        sb6.append(", username=");
        String str = this.f118754e;
        sb6.append(str);
        sb6.append(" talker=");
        sb6.append((String) this.f118755f.f292782d);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.GetContactInterceptor", sb6.toString(), null);
        y7 y7Var = this.f118756g;
        if (y7Var != null) {
            y7Var.a(str, z16);
        }
        return oh5.f0.f319900a;
    }
}
