package com.tencent.mm.ui.chatting.component.appbrand;

import com.tencent.mm.ui.chatting.component.tb;
import hx4.r0;

/* loaded from: classes7.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandServiceComponent$1 f186999d;

    public a(AppBrandServiceComponent$1 appBrandServiceComponent$1) {
        this.f186999d = appBrandServiceComponent$1;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBrandServiceComponent$1 appBrandServiceComponent$1 = this.f186999d;
        if (appBrandServiceComponent$1.f186998d.f187014q) {
            ((tb) ((r0) appBrandServiceComponent$1.f186998d.f187020d.f315255c.a(r0.class))).D0(0);
        } else {
            ((tb) ((r0) appBrandServiceComponent$1.f186998d.f187020d.f315255c.a(r0.class))).D0(8);
        }
    }
}
