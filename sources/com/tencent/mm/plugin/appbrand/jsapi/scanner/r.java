package com.tencent.mm.plugin.appbrand.jsapi.scanner;

import android.content.Intent;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class r implements ue.l {

    /* renamed from: a */
    public final /* synthetic */ s f78070a;

    /* renamed from: b */
    public final /* synthetic */ c0 f78071b;

    /* renamed from: c */
    public final /* synthetic */ int f78072c;

    public r(s sVar, c0 c0Var, int i16) {
        this.f78070a = sVar;
        this.f78071b = c0Var;
        this.f78072c = i16;
    }

    @Override // ue.l
    public final boolean a(int i16, int i17, Intent intent) {
        s sVar = this.f78070a;
        if (i16 != (sVar.hashCode() & 65535)) {
            return false;
        }
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = Integer.valueOf(i17);
        objArr[2] = Boolean.valueOf(intent != null);
        m2.j("MicroMsg.JsApiScanItem", "scanItem onResult requestCode: %d, resultCode: %d, data != null: %b", objArr);
        int i18 = this.f78072c;
        c0 c0Var = this.f78071b;
        if (i17 != -1) {
            if (i17 != 0) {
                c0Var.a(i18, sVar.o("fail"));
            } else {
                c0Var.a(i18, sVar.o("cancel"));
            }
        } else if (intent != null) {
            HashMap map = new HashMap();
            String stringExtra = intent.getStringExtra("key_scan_goods_result_req_key");
            m2.j("MicroMsg.JsApiScanItem", "scanItem onResult reqKey: %s", stringExtra);
            kotlin.jvm.internal.o.d(stringExtra);
            map.put("reqKey", stringExtra);
            c0Var.a(i18, sVar.r("ok", map));
        } else {
            c0Var.a(i18, sVar.o("fail"));
        }
        return true;
    }
}
