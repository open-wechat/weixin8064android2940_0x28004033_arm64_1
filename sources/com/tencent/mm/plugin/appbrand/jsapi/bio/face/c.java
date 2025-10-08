package com.tencent.mm.plugin.appbrand.jsapi.bio.face;

import android.content.Intent;
import com.tencent.mm.plugin.appbrand.utils.y4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class c implements ue.l {

    /* renamed from: a */
    public final /* synthetic */ boolean f75403a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.nfc.e f75404b;

    /* renamed from: c */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f75405c;

    /* renamed from: d */
    public final /* synthetic */ int f75406d;

    /* renamed from: e */
    public final /* synthetic */ d f75407e;

    public c(d dVar, boolean z16, com.tencent.mm.plugin.appbrand.jsapi.nfc.e eVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        this.f75407e = dVar;
        this.f75403a = z16;
        this.f75404b = eVar;
        this.f75405c = lVar;
        this.f75406d = i16;
    }

    @Override // ue.l
    public boolean a(int i16, int i17, Intent intent) {
        if (this.f75403a) {
            ((y4) this.f75404b).a(true);
        }
        int intExtra = intent != null ? intent.getIntExtra("err_code", 90199) : 90199;
        int i18 = this.f75406d;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f75405c;
        d dVar = this.f75407e;
        if (i16 == 1000) {
            m2.j("MicroMsg.JsApiFaceAsyncBase", "requestWxFacePictureVerify errCode: %d", Integer.valueOf(intExtra));
            if (intExtra == 0) {
                d.C(dVar, lVar, i18, intent != null ? intent.getExtras() : null, "ok");
            } else if (intExtra == 90100) {
                d.C(dVar, lVar, i18, intent != null ? intent.getExtras() : null, "cancel");
            } else {
                d.C(dVar, lVar, i18, intent != null ? intent.getExtras() : null, "fail");
            }
            return true;
        }
        if (i16 != 1001) {
            return false;
        }
        m2.j("MicroMsg.JsApiFaceAsyncBase", "hy: REQUEST_FACE_DETECT_WITH_VIDEO errCode: %d", Integer.valueOf(intExtra));
        if (intExtra == 0) {
            d.C(dVar, lVar, i18, intent != null ? intent.getExtras() : null, "ok");
        } else if (intExtra == 90100) {
            d.C(dVar, lVar, i18, intent != null ? intent.getExtras() : null, "cancel");
        } else {
            d.C(dVar, lVar, i18, intent != null ? intent.getExtras() : null, "fail");
        }
        return true;
    }
}
