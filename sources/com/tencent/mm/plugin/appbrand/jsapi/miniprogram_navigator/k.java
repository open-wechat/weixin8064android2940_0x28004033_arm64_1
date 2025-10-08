package com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator;

import android.os.Bundle;
import android.os.Parcelable;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class k extends com.tencent.luggage.sdk.launching.h {

    /* renamed from: e */
    public final /* synthetic */ com.tencent.luggage.sdk.jsapi.component.service.x f77386e;

    /* renamed from: f */
    public final /* synthetic */ int f77387f;

    /* renamed from: g */
    public final /* synthetic */ l f77388g;

    public k(l lVar, com.tencent.luggage.sdk.jsapi.component.service.x xVar, int i16) {
        this.f77388g = lVar;
        this.f77386e = xVar;
        this.f77387f = i16;
    }

    @Override // com.tencent.luggage.sdk.launching.h
    public void a(Parcelable parcelable) {
        Bundle bundle = (Bundle) parcelable;
        l lVar = this.f77388g;
        int i16 = this.f77387f;
        com.tencent.luggage.sdk.jsapi.component.service.x xVar = this.f77386e;
        if (bundle == null) {
            xVar.a(i16, lVar.o("fail:internal error"));
            return;
        }
        bundle.setClassLoader(l.class.getClassLoader());
        if (bundle.get("KEY_PRECONDITION_RESULT") != null) {
            xVar.a(i16, lVar.o("ok"));
            return;
        }
        String string = bundle.getString("KEY_PRECONDITION_ERR_REASON");
        boolean z16 = x8.f182599a;
        if (string == null) {
            string = "";
        }
        xVar.a(i16, lVar.o("fail ".concat(string)));
    }
}
