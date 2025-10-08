package com.tencent.mm.plugin.appbrand.jsapi;

import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandShowToastEvent;

/* loaded from: classes8.dex */
public final class h1 implements s44.g1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i1 f76481a;

    public h1(i1 i1Var) {
        this.f76481a = i1Var;
    }

    @Override // s44.g1
    public final void onFinishAction(int i16, String str, e64.r0 r0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiSetTextStatus", "setTextStatusWithCallback result = " + i16 + ", errMsg = " + str + ", info = " + r0Var, null);
        if (i16 == 0) {
            yr.e eVar = (yr.e) bv4.n0.c(yr.e.class);
            String string = this.f76481a.getString(R.string.f46528yf);
            kotlin.jvm.internal.o.f(string, "access$getString(...)");
            eVar.C6(new AppBrandShowToastEvent(R.raw.icons_outlined_done, string));
        }
    }
}
