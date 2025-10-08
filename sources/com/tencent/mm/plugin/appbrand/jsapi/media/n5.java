package com.tencent.mm.plugin.appbrand.jsapi.media;

import java.util.HashMap;

/* loaded from: classes8.dex */
public class n5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n7 f77102d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f77103e;

    /* renamed from: f */
    public final /* synthetic */ int f77104f;

    /* renamed from: g */
    public final /* synthetic */ o5 f77105g;

    public n5(o5 o5Var, n7 n7Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        this.f77105g = o5Var;
        this.f77102d = n7Var;
        this.f77103e = lVar;
        this.f77104f = i16;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        boolean z16;
        int iA = p7.a(this.f77102d.f77106a);
        o5 o5Var = this.f77105g;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f77103e;
        int i16 = this.f77104f;
        o5Var.getClass();
        if (iA == -50006) {
            z16 = false;
        } else {
            if (iA != 1) {
                if (iA != 2) {
                    switch (iA) {
                        case -50002:
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiCompressVideo", "fail:compress failed, video duration error", null);
                            lVar.a(i16, o5Var.o("fail:compress failed, video duration error"));
                            break;
                        case -50001:
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiCompressVideo", "fail:compress failed, file not exist", null);
                            lVar.a(i16, o5Var.o("fail:file doesn't exist"));
                            break;
                    }
                }
                z16 = false;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiCompressVideo", "fail:compress failed, file type not be supported", null);
                lVar.a(i16, o5Var.o("fail:compress failed, video type not be supported"));
            }
            z16 = true;
        }
        if (z16) {
            this.f77105g.f77129g.compareAndSet(true, false);
            return;
        }
        com.tencent.mm.plugin.appbrand.jsapi.l lVar2 = this.f77103e;
        if (lVar2 == null || lVar2.getFileSystem() == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiCompressVideo", "component or file system is null", null);
            this.f77105g.f77129g.compareAndSet(true, false);
            return;
        }
        if (iA == 2) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiCompressVideo", "file not be compressed, cuz unnecessary", null);
            zc1.e0 e0Var = new zc1.e0();
            this.f77103e.getFileSystem().createTempFileFrom(new com.tencent.mm.vfs.r6(this.f77102d.f77106a), "mp4", false, e0Var);
            HashMap map = new HashMap();
            map.put("tempFilePath", e0Var.f443487a);
            map.put("size", Long.valueOf(Math.round((com.tencent.mm.vfs.w6.l(this.f77102d.f77106a) * 1.0d) / 1024.0d)));
            this.f77103e.a(this.f77104f, this.f77105g.r("ok", map));
            this.f77105g.f77129g.compareAndSet(true, false);
            return;
        }
        String strD = p7.d(this.f77102d);
        if (!com.tencent.mm.vfs.w6.k(strD)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiCompressVideo", "compressed file not exist", null);
            this.f77103e.a(this.f77104f, this.f77105g.o("fail:compress failed, generate path failed"));
            this.f77105g.f77129g.compareAndSet(true, false);
            return;
        }
        zc1.e0 e0Var2 = new zc1.e0();
        this.f77103e.getFileSystem().createTempFileFrom(new com.tencent.mm.vfs.r6(strD), null, false, e0Var2);
        HashMap map2 = new HashMap();
        map2.put("tempFilePath", e0Var2.f443487a);
        map2.put("size", Long.valueOf(Math.round((com.tencent.mm.vfs.w6.l(strD) * 1.0d) / 1024.0d)));
        this.f77103e.a(this.f77104f, this.f77105g.r("ok", map2));
        this.f77105g.f77129g.compareAndSet(true, false);
    }
}
