package com.tencent.mm.plugin.appbrand.jsapi.profile;

import android.content.Intent;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes.dex */
public final class d implements com.tencent.mm.plugin.appbrand.ipc.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f77900a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f77901b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f77902c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f77903d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f77904e;

    public d(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, e eVar, String str, String str2) {
        this.f77900a = lVar;
        this.f77901b = i16;
        this.f77902c = eVar;
        this.f77903d = str;
        this.f77904e = str2;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.u
    public void onReceiveResult(AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) {
        ProfileResult profileResult = (ProfileResult) appBrandProxyUIProcessTask$ProcessResult;
        m2.j("MicroMsg.JsApiOpenUserProfile", "onReceiveResult resultCode:%d", Integer.valueOf(profileResult.f77881d));
        int i16 = profileResult.f77881d;
        e eVar = this.f77902c;
        int i17 = this.f77901b;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f77900a;
        if (i16 == 0) {
            lVar.a(i17, eVar.o("fail"));
            return;
        }
        if (i16 != 1) {
            if (i16 != 2) {
                lVar.a(i17, eVar.o("fail"));
                return;
            } else {
                lVar.a(i17, eVar.o("cancel"));
                return;
            }
        }
        Intent intent = new Intent();
        String str = this.f77903d;
        if (!x8.K0(str)) {
            intent.putExtra("key_add_contact_report_info", str);
        }
        if ((profileResult.f77882e & 1) != 0) {
            m2.j("MicroMsg.JsApiOpenUserProfile", "onReceiveResult, fail:not user contact", null);
            lVar.a(i17, eVar.o("fail:not user contact"));
        } else {
            intent.putExtra("Contact_User", this.f77904e);
            oq4.l.j(lVar.getF139119d(), Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
            lVar.a(i17, eVar.o("ok"));
        }
    }
}
