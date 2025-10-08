package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Context;
import android.content.Intent;

/* loaded from: classes.dex */
public final class v4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f78588d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Intent f78589e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.t8 f78590f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f78591g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ w4 f78592h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v4(Context context, Intent intent, com.tencent.mm.plugin.appbrand.t8 t8Var, int i16, w4 w4Var) {
        super(0);
        this.f78588d = context;
        this.f78589e = intent;
        this.f78590f = t8Var;
        this.f78591g = i16;
        this.f78592h = w4Var;
    }

    @Override // di5.a
    public Object invoke() {
        ue.h.a(this.f78588d).j(this.f78589e, new u4(this.f78590f, this.f78591g, this.f78592h));
        return oh5.f0.f319900a;
    }
}
