package com.tencent.mm.plugin.wepkg.model;

import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.xweb.y0;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import wq4.xn0;
import wq4.zn0;

/* loaded from: classes6.dex */
public class s extends b {

    /* renamed from: d */
    public final WepkgVersion f178246d;

    /* renamed from: e */
    public final o f178247e;

    /* renamed from: f */
    public final Map f178248f;

    /* renamed from: g */
    public final String f178249g;

    public s(int i16, boolean z16, String str) {
        super(i16, z16, str);
        this.f178249g = rv.f32703b;
    }

    public y0 a(String str) {
        o oVar;
        y0 y0Var = null;
        if (x8.K0(str)) {
            return null;
        }
        Map map = this.f178248f;
        if (map != null && map.get(str) != null) {
            WepkgPreloadFile wepkgPreloadFile = (WepkgPreloadFile) this.f178248f.get(str);
            if (!x8.K0(wepkgPreloadFile.f178149g)) {
                r6 r6Var = new r6(wepkgPreloadFile.f178149g);
                if (r6Var.m() && r6Var.x() && r6Var.z() == wepkgPreloadFile.f178154o) {
                    try {
                        m2.j("MicroMsg.Wepkg.WepkgInterceptor", "rid hit preload file. rid:%s, localPath:%s", str, wepkgPreloadFile.f178149g);
                        return new y0(wepkgPreloadFile.f178151i, this.f178249g, w6.D(r6Var));
                    } catch (FileNotFoundException unused) {
                    }
                }
            }
        }
        o oVar2 = this.f178247e;
        if (oVar2 == null) {
            return null;
        }
        String str2 = this.f178249g;
        if (x8.L0(oVar2.f178235f) || oVar2.f178233d < 4 || x8.K0(str)) {
            m2.e("MicroMsg.Wepkg.WePkgReader", "mFileIndexList is null", null);
            return null;
        }
        Iterator it = oVar2.f178235f.iterator();
        while (it.hasNext()) {
            zn0 zn0Var = (zn0) it.next();
            String str3 = zn0Var.f416236d;
            if (str3 == null) {
                str3 = "";
            }
            if (str3.equals(str)) {
                if (oVar2.e(zn0Var.f416239g)) {
                    m2.j("MicroMsg.Wepkg.WePkgReader", "filename (%s) is media resource", str);
                    return y0Var;
                }
                int i16 = zn0Var.f416238f;
                if (i16 <= 5242880) {
                    try {
                        m2.j("MicroMsg.Wepkg.WePkgReader", "rid hit big package. rid:%s", str);
                        oVar = oVar2;
                        try {
                            y0 y0Var2 = new y0(zn0Var.f416239g, str2, new hm4.b(oVar2.f178230a, oVar2.f178233d + zn0Var.f416237e, zn0Var.f416238f));
                            if (!x8.L0(zn0Var.f416240h)) {
                                HashMap map2 = new HashMap();
                                Iterator it5 = zn0Var.f416240h.iterator();
                                while (it5.hasNext()) {
                                    xn0 xn0Var = (xn0) it5.next();
                                    map2.put(xn0Var.f414490d, xn0Var.f414491e);
                                }
                                y0Var2.f204627e = map2;
                            }
                            return y0Var2;
                        } catch (IOException e16) {
                            e = e16;
                            m2.e("MicroMsg.Wepkg.WePkgReader", "filename = %s, offset = %d, size = %d, mimeType = %s, e = %s", str, Long.valueOf(zn0Var.f416237e), Integer.valueOf(zn0Var.f416238f), zn0Var.f416239g, e.getMessage());
                            oVar2 = oVar;
                            y0Var = null;
                        }
                    } catch (IOException e17) {
                        e = e17;
                        oVar = oVar2;
                    }
                } else {
                    oVar = oVar2;
                    m2.j("MicroMsg.Wepkg.WePkgReader", "fileSize(%d) > limitSize(%d), filename = %s, offset = %d, mimeType = %s", Integer.valueOf(i16), 5242880L, str, Long.valueOf(zn0Var.f416237e), zn0Var.f416239g);
                }
                oVar2 = oVar;
                y0Var = null;
            }
        }
        return null;
    }

    public s(WepkgVersion wepkgVersion, o oVar, Map map) {
        super(0, true, wepkgVersion.f178160f);
        this.f178249g = rv.f32703b;
        this.f178246d = wepkgVersion;
        this.f178247e = oVar;
        this.f178248f = map;
        if (x8.K0(wepkgVersion.f178173v)) {
            return;
        }
        this.f178249g = wepkgVersion.f178173v;
    }
}
