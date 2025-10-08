package com.tencent.mm.plugin.appbrand.jsapi.finder;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import com.tencent.mm.plugin.appbrand.widget.halfscreen.HalfScreenManger$EventOnHalfPageCommonHeaderShareButtonClick;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import java.util.Map;
import wq4.vi2;

/* loaded from: classes8.dex */
public final class b0 implements com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.g f76406a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f76407b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f76408c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vi2 f76409d;

    public b0(com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.g gVar, com.tencent.mm.plugin.appbrand.y yVar, String str, vi2 vi2Var) {
        this.f76406a = gVar;
        this.f76407b = yVar;
        this.f76408c = str;
        this.f76409d = vi2Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.g
    public void a(boolean z16, String str) {
        com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.g gVar = this.f76406a;
        if (gVar != null) {
            gVar.a(z16, str);
        }
        if (z16) {
            final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
            final String str2 = this.f76408c;
            final vi2 vi2Var = this.f76409d;
            final com.tencent.mm.plugin.appbrand.y yVar = this.f76407b;
            new IListener<HalfScreenManger$EventOnHalfPageCommonHeaderShareButtonClick>(str2, vi2Var, b0Var) { // from class: com.tencent.mm.plugin.appbrand.jsapi.finder.JsApiNavigateToMiniProgramForFinderProductShare$createNavigatorCallback$1$onNavigateResult$1

                /* renamed from: e, reason: collision with root package name */
                public final /* synthetic */ String f76378e;

                /* renamed from: f, reason: collision with root package name */
                public final /* synthetic */ vi2 f76379f;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(b0Var);
                    this.f76378e = str2;
                    this.f76379f = vi2Var;
                    AppBrandRuntime runtime = this.f76377d.getRuntime();
                    kotlin.jvm.internal.o.d(runtime);
                    runtime.M.a(new a0(this));
                    this.__eventId = -649149463;
                }

                @Override // com.tencent.mm.sdk.event.IListener
                public boolean callback(IEvent iEvent) {
                    HalfScreenManger$EventOnHalfPageCommonHeaderShareButtonClick event = (HalfScreenManger$EventOnHalfPageCommonHeaderShareButtonClick) iEvent;
                    kotlin.jvm.internal.o.g(event, "event");
                    if (!kotlin.jvm.internal.o.b(event.f85888g, this.f76378e)) {
                        return false;
                    }
                    Context context = this.f76377d.getContext();
                    JsApiNavigateToMiniProgramForFinderProductShare$NotifyClickRequest jsApiNavigateToMiniProgramForFinderProductShare$NotifyClickRequest = new JsApiNavigateToMiniProgramForFinderProductShare$NotifyClickRequest(this.f76379f);
                    Map map = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
                    AppBrandProcessProxyUI.N6(context, AppBrandProcessProxyUI.class, jsApiNavigateToMiniProgramForFinderProductShare$NotifyClickRequest, null, null);
                    return true;
                }
            }.alive();
        }
    }
}
