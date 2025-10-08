package com.tencent.mm.plugin.appbrand.jsapi.media;

import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class i5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f77021d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f77022e;

    /* renamed from: f */
    public final /* synthetic */ int f77023f;

    /* renamed from: g */
    public final /* synthetic */ int f77024g;

    /* renamed from: h */
    public final /* synthetic */ int f77025h;

    /* renamed from: i */
    public final /* synthetic */ WeakReference f77026i;

    /* renamed from: m */
    public final /* synthetic */ int f77027m;

    /* renamed from: n */
    public final /* synthetic */ h5 f77028n;

    public i5(h5 h5Var, String str, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, int i17, int i18, WeakReference weakReference, int i19) {
        this.f77028n = h5Var;
        this.f77021d = str;
        this.f77022e = lVar;
        this.f77023f = i16;
        this.f77024g = i17;
        this.f77025h = i18;
        this.f77026i = weakReference;
        this.f77027m = i19;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f77021d;
        j5 j5VarA = ((x8.K0(str) || !str.startsWith("wxfile://")) ? new m5(null) : new k5(null)).a(this.f77022e, this.f77021d, this.f77023f, this.f77024g, this.f77025h);
        WeakReference weakReference = this.f77026i;
        if (weakReference.get() == null || !((com.tencent.mm.plugin.appbrand.jsapi.l) weakReference.get()).isRunning()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiCompressImage.javayhu", "worker:component is null", null);
            return;
        }
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = (com.tencent.mm.plugin.appbrand.jsapi.l) weakReference.get();
        h5 h5Var = this.f77028n;
        int i16 = this.f77027m;
        if (j5VarA != null) {
            boolean z16 = j5VarA.f77043a;
            String str2 = j5VarA.f77044b;
            if (z16 || !x8.K0(str2)) {
                if (!j5VarA.f77043a) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiCompressImage.javayhu", "worker:compress image fail, message:%s", str2);
                    lVar.a(i16, h5Var.q(str2, j5VarA.f77045c, null));
                    return;
                }
                HashMap map = new HashMap();
                map.put("tempFilePath", str2);
                h5Var.getClass();
                String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                map.put("errno", 0);
                lVar.a(i16, h5Var.t("ok", map));
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiCompressImage.javayhu", "worker:compress image fail", null);
        lVar.a(i16, h5Var.q("fail:compress image fail", j5VarA.f77045c, null));
    }
}
