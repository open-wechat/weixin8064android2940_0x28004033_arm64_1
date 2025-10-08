package com.tencent.mm.plugin.appbrand.jsapi;

import com.tencent.mm.autogen.events.FavoriteOperationEvent;

/* loaded from: classes13.dex */
public class e3 implements com.tencent.mm.ui.widget.snackbar.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f3 f76030a;

    public e3(f3 f3Var) {
        this.f76030a = f3Var;
    }

    @Override // com.tencent.mm.ui.widget.snackbar.g
    public void a() {
        FavoriteOperationEvent favoriteOperationEvent = new FavoriteOperationEvent();
        dl.ba baVar = favoriteOperationEvent.f51591g;
        baVar.f212390a = 35;
        baVar.f212397h = this.f76030a.getActivityContext();
        favoriteOperationEvent.e();
    }
}
