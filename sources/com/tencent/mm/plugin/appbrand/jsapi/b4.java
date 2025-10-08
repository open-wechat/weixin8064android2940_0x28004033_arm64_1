package com.tencent.mm.plugin.appbrand.jsapi;

import java.util.List;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class b4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f75361d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f4 f75362e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b4(int i16, f4 f4Var) {
        super(1);
        this.f75361d = i16;
        this.f75362e = f4Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        List list = (List) obj;
        kotlin.jvm.internal.o.g(list, "list");
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.FULL.JsApiBatchGetContact", "Loader(" + this.f75361d + ").onLoaded, list.size:" + list.size(), null);
        this.f75362e.apply(list);
        return oh5.f0.f319900a;
    }
}
