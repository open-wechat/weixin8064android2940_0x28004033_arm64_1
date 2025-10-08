package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Bundle;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class ae implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.t8 f74318d;

    /* renamed from: e */
    public final /* synthetic */ int f74319e;

    /* renamed from: f */
    public final /* synthetic */ de f74320f;

    public ae(de deVar, com.tencent.mm.plugin.appbrand.t8 t8Var, int i16) {
        this.f74320f = deVar;
        this.f74318d = t8Var;
        this.f74319e = i16;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        int i16 = bundle.getInt("ret", 1);
        de deVar = this.f74320f;
        int i17 = this.f74319e;
        com.tencent.mm.plugin.appbrand.t8 t8Var = this.f74318d;
        if (i16 == 0) {
            HashMap map = new HashMap();
            map.put("fileUrl", bundle.getString("fileUrl", ""));
            map.put("thumbUrl", bundle.getString("thumbUrl", ""));
            t8Var.a(i17, deVar.r("ok", map));
            return;
        }
        if (i16 == 1) {
            t8Var.a(i17, deVar.o("fail:cdn com upload error"));
            return;
        }
        if (i16 == 2) {
            t8Var.a(i17, deVar.o("fail:cdn com call error"));
            return;
        }
        if (i16 == 3) {
            t8Var.a(i17, deVar.o("fail:cancel succeed"));
            return;
        }
        if (i16 != 4) {
            t8Var.a(i17, deVar.o("fail:cdn com upload error"));
            return;
        }
        t8Var.a(i17, deVar.o("fail:cancel cdn com upload cancel: " + bundle.getLong("progress")));
    }
}
