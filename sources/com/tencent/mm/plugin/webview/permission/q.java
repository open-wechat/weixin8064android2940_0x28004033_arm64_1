package com.tencent.mm.plugin.webview.permission;

import oh5.f0;

/* loaded from: classes6.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f173395d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f173396e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f173397f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f173398g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f173399h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f173400i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(r rVar, int i16, boolean z16, String str, String str2, Object obj) {
        super(0);
        this.f173395d = rVar;
        this.f173396e = i16;
        this.f173397f = z16;
        this.f173398g = str;
        this.f173399h = str2;
        this.f173400i = obj;
    }

    @Override // di5.a
    public Object invoke() {
        a aVar = (a) this.f173395d.f173401a.get();
        if (aVar != null) {
            aVar.h(this.f173396e, this.f173397f, this.f173398g, this.f173399h, this.f173400i);
        }
        return f0.f319900a;
    }
}
