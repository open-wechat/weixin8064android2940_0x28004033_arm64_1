package com.tencent.mm.plugin.appbrand.jsapi.bio.soter;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import ue.l;

/* loaded from: classes.dex */
public class j implements l {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f75436a;

    /* renamed from: b */
    public final /* synthetic */ int f75437b;

    /* renamed from: c */
    public final /* synthetic */ k f75438c;

    public j(k kVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        this.f75438c = kVar;
        this.f75436a = lVar;
        this.f75437b = i16;
    }

    @Override // ue.l
    public boolean a(int i16, int i17, Intent intent) {
        if (i16 != 1000) {
            return false;
        }
        int i18 = this.f75437b;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f75436a;
        k kVar = this.f75438c;
        if (i17 == -1) {
            m2.j("MicroMsg.JsApiStartSoterAuthentication", "hy: soter auth ok", null);
            k.C(kVar, lVar, i18, intent != null ? intent.getExtras() : null, "ok");
        } else if (i17 == 1) {
            m2.s("MicroMsg.JsApiStartSoterAuthentication", "hy: soter auth failed", null);
            k.C(kVar, lVar, i18, intent != null ? intent.getExtras() : null, "fail");
        } else {
            m2.e("MicroMsg.JsApiStartSoterAuthentication", "hy: soter user cancelled", null);
            k.C(kVar, lVar, i18, intent != null ? intent.getExtras() : null, "cancel");
        }
        return true;
    }
}
