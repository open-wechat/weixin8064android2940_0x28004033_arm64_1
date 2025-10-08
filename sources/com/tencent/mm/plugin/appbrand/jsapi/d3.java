package com.tencent.mm.plugin.appbrand.jsapi;

/* loaded from: classes13.dex */
public class d3 implements com.tencent.mm.ui.widget.snackbar.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ JsApiAddToFavorites$IPCFavResult f76015a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f3 f76016b;

    public d3(f3 f3Var, JsApiAddToFavorites$IPCFavResult jsApiAddToFavorites$IPCFavResult) {
        this.f76016b = f3Var;
        this.f76015a = jsApiAddToFavorites$IPCFavResult;
    }

    @Override // com.tencent.mm.ui.widget.snackbar.h
    public void a() {
    }

    @Override // com.tencent.mm.ui.widget.snackbar.h
    public void onHide() {
        this.f76016b.finishProcess(this.f76015a);
    }

    @Override // com.tencent.mm.ui.widget.snackbar.h
    public void onShow() {
    }
}
