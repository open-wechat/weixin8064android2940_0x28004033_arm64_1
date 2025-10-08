package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes8.dex */
public class c implements ab {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f81411a;

    public c(a aVar) {
        this.f81411a = aVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.ab
    public void a(AppBrandPageFullScreenView appBrandPageFullScreenView) {
        a aVar = this.f81411a;
        if (((com.tencent.luggage.sdk.jsapi.component.b) aVar.F()).W == null) {
            com.tencent.mm.sdk.platformtools.m2.e("Luggage.AbstractMPPageViewRenderer", "FullScreenViewAttach getContainerPage is null, check time sequence, err, appId[%s], url[%s]", aVar.H(), aVar.f81321m);
        } else {
            ((com.tencent.luggage.sdk.jsapi.component.b) aVar.F()).W.j((p5) aVar.F(), appBrandPageFullScreenView);
        }
    }
}
