package com.tencent.mm.plugin.appbrand.jsapi.file;

import com.google.android.gms.common.util.AndroidUtilsLight;
import com.tencent.mm.vfs.r6;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class e0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f76269d;

    /* renamed from: e */
    public final /* synthetic */ String f76270e;

    /* renamed from: f */
    public final /* synthetic */ int f76271f;

    /* renamed from: g */
    public final /* synthetic */ String f76272g;

    /* renamed from: h */
    public final /* synthetic */ f0 f76273h;

    public e0(f0 f0Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str, int i16, String str2) {
        this.f76273h = f0Var;
        this.f76269d = lVar;
        this.f76270e = str;
        this.f76271f = i16;
        this.f76272g = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        r6 r6Var;
        String strC;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f76269d;
        if (lVar.isRunning()) {
            r6 absoluteFile = lVar.getFileSystem().getAbsoluteFile(this.f76270e);
            f0 f0Var = this.f76273h;
            int i16 = this.f76271f;
            if (absoluteFile == null) {
                lVar.a(i16, f0Var.o("fail:file doesn't exist"));
                return;
            }
            r6Var = new r6(absoluteFile.o());
            String str = this.f76272g;
            str.getClass();
            switch (str) {
                case "sha256":
                    strC = f0.C(new r6(r6Var.o()), "SHA-256");
                    break;
                case "md5":
                    strC = rj.k.e(r6Var.o());
                    break;
                case "sha1":
                    strC = f0.C(new r6(r6Var.o()), AndroidUtilsLight.DIGEST_ALGORITHM_SHA1);
                    break;
                default:
                    strC = "";
                    break;
            }
            HashMap map = new HashMap(2);
            map.put("size", Long.valueOf(r6Var.z()));
            map.put("digest", strC);
            lVar.a(i16, f0Var.r("ok", map));
        }
    }
}
