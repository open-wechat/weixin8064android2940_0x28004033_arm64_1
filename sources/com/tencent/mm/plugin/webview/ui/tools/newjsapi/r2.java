package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Context;

/* loaded from: classes.dex */
public final class r2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176356d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f176357e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r2(gj4.j jVar, float f16) {
        super(0);
        this.f176356d = jVar;
        this.f176357e = f16;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f176356d.f247396a;
        float f16 = this.f176357e;
        c71.x1.e(context, f16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleDeviceInfo", "setScreenBrightness, brightness:" + f16, null);
        return oh5.f0.f319900a;
    }
}
