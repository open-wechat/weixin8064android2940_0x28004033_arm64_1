package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Context;

/* loaded from: classes.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.feature.emoji.api.o6 f176242d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176243e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f176244f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f176245g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f176246h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f176247i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Long f176248m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Boolean f176249n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(com.tencent.mm.feature.emoji.api.o6 o6Var, gj4.j jVar, String str, String str2, int i16, String str3, Long l16, Boolean bool) {
        super(0);
        this.f176242d = o6Var;
        this.f176243e = jVar;
        this.f176244f = str;
        this.f176245g = str2;
        this.f176246h = i16;
        this.f176247i = str3;
        this.f176248m = l16;
        this.f176249n = bool;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.feature.emoji.api.o6 service = this.f176242d;
        kotlin.jvm.internal.o.f(service, "$service");
        Context context = this.f176243e.f247396a;
        String str = this.f176244f;
        String str2 = this.f176245g;
        int i16 = this.f176246h;
        ((com.tencent.mm.feature.emoji.r3) service).Sa(context, str, str2, i16, this.f176247i, this.f176248m, Integer.valueOf(1000000 + i16), this.f176249n, null, null, null);
        return oh5.f0.f319900a;
    }
}
