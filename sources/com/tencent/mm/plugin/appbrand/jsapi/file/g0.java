package com.tencent.mm.plugin.appbrand.jsapi.file;

import com.tencent.mm.vfs.r6;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* loaded from: classes6.dex */
public class g0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f76285d;

    /* renamed from: e */
    public final /* synthetic */ String f76286e;

    /* renamed from: f */
    public final /* synthetic */ int f76287f;

    /* renamed from: g */
    public final /* synthetic */ h0 f76288g;

    public g0(h0 h0Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str, int i16) {
        this.f76288g = h0Var;
        this.f76285d = lVar;
        this.f76286e = str;
        this.f76287f = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f76285d;
        if (lVar.isRunning()) {
            com.tencent.mm.plugin.appbrand.appstorage.t1 fileSystem = lVar.getFileSystem();
            String str = this.f76286e;
            r6 absoluteFile = fileSystem.getAbsoluteFile(str);
            h0 h0Var = this.f76288g;
            int i16 = this.f76287f;
            if (absoluteFile == null) {
                lVar.a(i16, h0Var.o(String.format(Locale.US, "fail no such file \"%s\"", str)));
                return;
            }
            HashMap map = new HashMap(3);
            map.put("size", Long.valueOf(absoluteFile.z()));
            map.put("createTime", Long.valueOf(TimeUnit.MILLISECONDS.toSeconds(absoluteFile.y())));
            lVar.a(i16, h0Var.r("ok", map));
        }
    }
}
