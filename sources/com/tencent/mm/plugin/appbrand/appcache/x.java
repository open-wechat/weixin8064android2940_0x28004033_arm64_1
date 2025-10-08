package com.tencent.mm.plugin.appbrand.appcache;

import wq4.bj3;
import wq4.cj3;

/* loaded from: classes2.dex */
public final class x extends com.tencent.mm.ipcinvoker.wx_extension.c {

    /* renamed from: d, reason: collision with root package name */
    public final String f71632d;

    /* renamed from: e, reason: collision with root package name */
    public final String f71633e;

    /* renamed from: f, reason: collision with root package name */
    public final int f71634f;

    public x(String appId, int i16) {
        kotlin.jvm.internal.o.g(appId, "appId");
        bj3 bj3Var = new bj3();
        bj3Var.f395611d = appId;
        bj3Var.f395612e = false;
        bj3Var.f395613f = i16;
        super(bj3Var, new cj3());
        this.f71632d = "CgiGetWxaDebugInfo";
        this.f71633e = "/cgi-bin/mmbiz-bin/wxaapp/getwxadebuginfo";
        this.f71634f = 1113;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.c
    public int a() {
        return this.f71634f;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.c
    public String b() {
        return this.f71632d;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.c
    public String c() {
        return this.f71633e;
    }
}
