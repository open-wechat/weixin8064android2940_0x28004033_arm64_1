package com.tencent.mm.plugin.appbrand.jsapi;

import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class e4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f76031d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WeakReference f76032e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h4 f76033f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e4(int i16, WeakReference weakReference, h4 h4Var) {
        super(1);
        this.f76031d = i16;
        this.f76032e = weakReference;
        this.f76033f = h4Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str;
        String str2 = (String) obj;
        StringBuilder sb6 = new StringBuilder("Loader(");
        int i16 = this.f76031d;
        sb6.append(i16);
        sb6.append(").onError, errMsg:");
        sb6.append(str2);
        com.tencent.mm.sdk.platformtools.m2.e("Luggage.FULL.JsApiBatchGetContact", sb6.toString(), null);
        com.tencent.mm.plugin.appbrand.y yVar = (com.tencent.mm.plugin.appbrand.y) this.f76032e.get();
        if (yVar != null) {
            StringBuilder sb7 = new StringBuilder("fail");
            if (str2 == null || str2.length() == 0) {
                str = "";
            } else {
                str = ":" + str2;
            }
            sb7.append(str);
            yVar.a(i16, this.f76033f.o(sb7.toString()));
        }
        return oh5.f0.f319900a;
    }
}
