package com.tencent.mm.plugin.appbrand.jsapi;

import java.lang.ref.WeakReference;
import java.util.List;

/* loaded from: classes6.dex */
public final class c4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f75644d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f4 f75645e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WeakReference f75646f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f75647g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c4(int i16, f4 f4Var, WeakReference weakReference, String str) {
        super(1);
        this.f75644d = i16;
        this.f75645e = f4Var;
        this.f75646f = weakReference;
        this.f75647g = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        List list = (List) obj;
        kotlin.jvm.internal.o.g(list, "list");
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.FULL.JsApiBatchGetContact", "Loader(" + this.f75644d + ").onUpdated, list.size:" + list.size(), null);
        if (!this.f75645e.apply(list).booleanValue()) {
            v3.f78587i.a((com.tencent.mm.plugin.appbrand.y) this.f75646f.get(), list, this.f75647g);
        }
        return oh5.f0.f319900a;
    }
}
