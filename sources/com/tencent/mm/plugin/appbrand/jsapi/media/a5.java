package com.tencent.mm.plugin.appbrand.jsapi.media;

import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.util.HashMap;

/* loaded from: classes8.dex */
public final class a5 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f76867a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f76868b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g5 f76869c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f76870d;

    public a5(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, g5 g5Var, y yVar) {
        this.f76867a = lVar;
        this.f76868b = i16;
        this.f76869c = g5Var;
        this.f76870d = yVar;
    }

    @Override // a65.a
    public Object call(Object obj) throws IOException {
        oh5.f0 f0Var;
        int iO;
        int iO2;
        String strR;
        com.tencent.mm.vfs.r6 r6Var = (com.tencent.mm.vfs.r6) obj;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        q7 q7Var = null;
        if (r6Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.JsApiChooseVideoNew", "get NULL selected, appId[" + this.f76867a.getAppId() + "], callbackId[" + this.f76868b + ']', null);
            e65.u.b().a(new Exception("fail:internal error"));
        } else {
            com.tencent.mm.plugin.appbrand.appstorage.t1 fileSystem = this.f76867a.getFileSystem();
            if (fileSystem != null) {
                g5 g5Var = this.f76869c;
                com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f76867a;
                int i16 = this.f76868b;
                zc1.e0 e0Var = new zc1.e0();
                String strO = r6Var.o();
                kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
                fileSystem.createTempFileFrom(r6Var, !wk5.i0.l(strO, ".mp4", false) ? "mp4" : null, false, e0Var);
                CharSequence charSequence = (CharSequence) e0Var.f443487a;
                if (charSequence == null || charSequence.length() == 0) {
                    strR = g5Var.o("fail create temp file failed");
                } else {
                    HashMap map = new HashMap();
                    map.put("tempFilePath", e0Var.f443487a);
                    String strO2 = r6Var.o();
                    kotlin.jvm.internal.o.f(strO2, "getAbsolutePath(...)");
                    if (com.tencent.mm.vfs.w6.k(strO2)) {
                        try {
                            fo.d dVar = new fo.d();
                            dVar.setDataSource(strO2);
                            int iO3 = x8.O(dVar.extractMetadata(24), 0);
                            if (iO3 == 90 || iO3 == 270) {
                                int iO4 = x8.O(dVar.extractMetadata(19), 0);
                                iO = x8.O(dVar.extractMetadata(18), 0);
                                iO2 = iO4;
                            } else {
                                iO2 = x8.O(dVar.extractMetadata(18), 0);
                                iO = x8.O(dVar.extractMetadata(19), 0);
                            }
                            long jU = x8.U(dVar.extractMetadata(9), 0L);
                            dVar.release();
                            q7Var = new q7(jU, com.tencent.mm.vfs.w6.l(strO2), iO2, iO);
                        } catch (Exception e16) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VideoMetaData", "MetaDataRetriever failed, e = " + e16, null);
                            q7Var = null;
                        }
                    }
                    if (q7Var != null) {
                        map.put("duration", Long.valueOf(Math.round(q7Var.f77167a / 1000.0d)));
                        map.put("size", Long.valueOf(q7Var.f77168b));
                        map.put("height", Integer.valueOf(q7Var.f77170d));
                        map.put("width", Integer.valueOf(q7Var.f77169c));
                    }
                    strR = g5Var.r("ok", map);
                }
                lVar.a(i16, strR);
                f0Var = f0Var2;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.JsApiChooseVideoNew", "on selected NULL fs appId[" + this.f76867a.getAppId() + "], callbackId[" + this.f76868b + ']', null);
                this.f76867a.a(this.f76868b, this.f76869c.o("fail:internal error"));
            }
            Object obj2 = ((x) this.f76870d).f77272a.get(0);
            com.tencent.mm.plugin.appbrand.jsapi.l lVar2 = this.f76867a;
            int i17 = this.f76868b;
            g5 g5Var2 = this.f76869c;
            y yVar = this.f76870d;
            com.tencent.mm.vfs.r6 r6Var2 = (com.tencent.mm.vfs.r6) obj2;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiChooseVideoNew", "on selected source[" + r6Var2.o() + "], selected[" + r6Var.o() + "], appId[" + lVar2.getAppId() + "], callbackId[" + i17 + ']', null);
            kotlin.jvm.internal.o.d(yVar);
            g5Var2.getClass();
            if (((x) yVar).f77273b == 2) {
                com.tencent.mm.vfs.w6.h(r6Var2.o());
            }
            if (!kotlin.jvm.internal.o.b(r6Var.o(), r6Var2.o())) {
                com.tencent.mm.vfs.w6.h(r6Var.o());
            }
        }
        return f0Var2;
    }
}
