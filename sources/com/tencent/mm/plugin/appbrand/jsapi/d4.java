package com.tencent.mm.plugin.appbrand.jsapi;

import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class d4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f76017d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WeakReference f76018e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f76019f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d4(int i16, WeakReference weakReference, String str) {
        super(0);
        this.f76017d = i16;
        this.f76018e = weakReference;
        this.f76019f = str;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.FULL.JsApiBatchGetContact", "Loader(" + this.f76017d + ").onNoUpdate", null);
        v3.f78587i.a((com.tencent.mm.plugin.appbrand.y) this.f76018e.get(), null, this.f76019f);
        return oh5.f0.f319900a;
    }
}
