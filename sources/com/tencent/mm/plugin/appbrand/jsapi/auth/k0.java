package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.launching.oc;

/* loaded from: classes6.dex */
public final class k0 extends l0 {

    /* renamed from: b, reason: collision with root package name */
    public final Context f75146b;

    /* renamed from: c, reason: collision with root package name */
    public final String f75147c;

    /* renamed from: d, reason: collision with root package name */
    public final int f75148d;

    /* renamed from: e, reason: collision with root package name */
    public final String f75149e;

    /* renamed from: f, reason: collision with root package name */
    public final int f75150f;

    /* renamed from: g, reason: collision with root package name */
    public final int f75151g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(Context context, String userName, int i16, String path, int i17, int i18) {
        super(null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(path, "path");
        this.f75146b = context;
        this.f75147c = userName;
        this.f75148d = i16;
        this.f75149e = path;
        this.f75150f = i17;
        this.f75151g = i18;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.l0
    public void a() {
        j11.w0 w0Var = new j11.w0();
        w0Var.f275950a = this.f75147c;
        w0Var.f275960f = this.f75149e;
        w0Var.f275967k = this.f75150f;
        w0Var.f275954c = this.f75148d;
        w0Var.f275956d = this.f75151g;
        ((oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ia(this.f75146b, w0Var);
    }
}
