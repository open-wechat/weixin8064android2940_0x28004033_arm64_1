package com.tencent.mm.plugin.appbrand.jsapi.profile;

import android.content.Intent;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes.dex */
public final class b implements com.tencent.mm.plugin.appbrand.ipc.u {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f77892a;

    /* renamed from: b */
    public final /* synthetic */ int f77893b;

    /* renamed from: c */
    public final /* synthetic */ c f77894c;

    /* renamed from: d */
    public final /* synthetic */ String f77895d;

    /* renamed from: e */
    public final /* synthetic */ int f77896e;

    /* renamed from: f */
    public final /* synthetic */ String f77897f;

    public b(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, c cVar, String str, int i17, String str2) {
        this.f77892a = lVar;
        this.f77893b = i16;
        this.f77894c = cVar;
        this.f77895d = str;
        this.f77896e = i17;
        this.f77897f = str2;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.u
    public void onReceiveResult(AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) {
        ProfileResult profileResult = (ProfileResult) appBrandProxyUIProcessTask$ProcessResult;
        c cVar = this.f77894c;
        int i16 = this.f77893b;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f77892a;
        if (profileResult == null) {
            m2.e("MicroMsg.JsApiOpenBizProfile", "onReceiveResult, null result", null);
            lVar.a(i16, cVar.o("fail"));
            return;
        }
        m2.j("MicroMsg.JsApiOpenBizProfile", "onReceiveResult resultCode:%d", Integer.valueOf(profileResult.f77881d));
        int i17 = profileResult.f77881d;
        if (i17 == 0) {
            lVar.a(i16, cVar.o("fail"));
            return;
        }
        if (i17 != 1) {
            if (i17 != 2) {
                lVar.a(i16, cVar.o("fail"));
                return;
            } else {
                lVar.a(i16, cVar.o("cancel"));
                return;
            }
        }
        Intent intent = new Intent();
        String str = this.f77895d;
        if (!x8.K0(str)) {
            intent.putExtra("key_add_contact_report_info", str);
        }
        if (!((profileResult.f77882e & 1) != 0)) {
            m2.j("MicroMsg.JsApiOpenBizProfile", "onReceiveResult, fail:not biz contact", null);
            lVar.a(i16, cVar.o("fail:not biz contact"));
            return;
        }
        intent.putExtra("Contact_Scene", this.f77896e);
        intent.putExtra("Contact_User", this.f77897f);
        intent.putExtra("key_use_new_contact_profile", true);
        lVar.k(new a(lVar, intent), 100L);
        lVar.a(i16, cVar.o("ok"));
    }
}
