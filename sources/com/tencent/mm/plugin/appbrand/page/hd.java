package com.tencent.mm.plugin.appbrand.page;

import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;

/* loaded from: classes8.dex */
public final class hd implements bb {

    /* renamed from: a */
    public final oh5.g f81631a;

    /* renamed from: b */
    public final /* synthetic */ id f81632b;

    public hd(id idVar) {
        this.f81632b = idVar;
        this.f81631a = oh5.h.b(oh5.i.f319905f, new gd(idVar));
    }

    @Override // com.tencent.mm.plugin.appbrand.page.bb
    public String a(String str) {
        if (!kotlin.jvm.internal.o.b(str, "WAWebview.js")) {
            return ((lb) this.f81631a.getValue()).a(str);
        }
        id idVar = this.f81632b;
        Object objS = idVar.s(ICommLibReader.class);
        kotlin.jvm.internal.o.d(objS);
        String strN = ((ICommLibReader) objS).n("WAWebview.js");
        kotlin.jvm.internal.o.d(strN);
        StringBuilder sb6 = new StringBuilder();
        com.tencent.mm.plugin.appbrand.jsapi.l lVarF = idVar.F();
        kotlin.jvm.internal.o.e(lVarF, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.page.MonkeyTestAppPageView");
        sb6.append(((fd) lVarF).f81534b2);
        sb6.append("\n\n");
        sb6.append(strN);
        return sb6.toString();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.bb
    public String b(String str) {
        return ((lb) this.f81631a.getValue()).b(str);
    }
}
