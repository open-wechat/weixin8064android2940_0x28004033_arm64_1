package i31;

import com.tencent.mm.plugin.appbrand.appstorage.i3;
import com.tencent.mm.plugin.appbrand.jsapi.file.f2;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.IOException;

/* loaded from: classes6.dex */
public abstract class d extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public c C(c0 c0Var, String str, boolean z16) {
        String strD = D(c0Var, str);
        if (strD == null) {
            m2.e("MicroMsg.WAGameJsApiScreenRecorderBase", "hy: can not generate!", null);
            return null;
        }
        m2.j("MicroMsg.WAGameJsApiScreenRecorderBase", "hy: creating file: %s", strD);
        if (w6.k(strD)) {
            m2.s("MicroMsg.WAGameJsApiScreenRecorderBase", "hy: file already exists, auto delete: %b", Boolean.valueOf(z16));
            if (!z16) {
                return null;
            }
            w6.h(strD);
        }
        r6 r6Var = new r6(z7.a(strD));
        w6.v(w6.s(strD));
        try {
            if (!r6Var.k()) {
                m2.s("MicroMsg.WAGameJsApiScreenRecorderBase", "hy: create file failed!", null);
                return null;
            }
            return new c(this, r6Var.o(), "wxfile://clientdata/" + str, null);
        } catch (IOException e16) {
            m2.n("MicroMsg.WAGameJsApiScreenRecorderBase", e16, "hy: create file failed!", new Object[0]);
            return null;
        }
    }

    public final String D(c0 c0Var, String str) {
        if (c0Var == null || x8.K0(str)) {
            Object[] objArr = new Object[2];
            objArr[0] = Boolean.valueOf(c0Var == null);
            objArr[1] = str;
            m2.s("MicroMsg.WAGameJsApiScreenRecorderBase", "hy: param error %b, %s", objArr);
            return null;
        }
        f2 f2Var = (f2) c0Var.getFileSystem();
        if (f2Var == null) {
            m2.s("MicroMsg.WAGameJsApiScreenRecorderBase", "hy: fs is null", null);
            return null;
        }
        String strConcat = ((i3) f2Var.a("wxfile://clientdata")).f71817d;
        if (!strConcat.endsWith("/")) {
            strConcat = strConcat.concat("/");
        }
        r6 r6Var = new r6(strConcat + ".nomedia");
        if (!r6Var.m()) {
            m2.j("MicroMsg.WAGameJsApiScreenRecorderBase", "hy: no nomedia file. trigger new", null);
            try {
                r6Var.k();
            } catch (IOException e16) {
                m2.n("MicroMsg.WAGameJsApiScreenRecorderBase", e16, "hy: create no media file failed!", new Object[0]);
            }
        }
        return strConcat + str;
    }

    public c E(c0 c0Var, String str, String str2, boolean z16, boolean z17) {
        m2.j("MicroMsg.WAGameJsApiScreenRecorderBase", "hy: request saveFileToClientData: %s, %b, %b", str, Boolean.valueOf(z16), Boolean.valueOf(z17));
        if (!w6.k(str)) {
            m2.s("MicroMsg.WAGameJsApiScreenRecorderBase", "hy: src file not exists!", null);
            return null;
        }
        String strD = D(c0Var, str2);
        if (strD == null) {
            m2.s("MicroMsg.WAGameJsApiScreenRecorderBase", "hy: can not generate dest file!", null);
            return null;
        }
        if (w6.k(strD)) {
            m2.s("MicroMsg.WAGameJsApiScreenRecorderBase", "hy: file already exists, auto delete: %b", Boolean.valueOf(z16));
            if (!z16) {
                return null;
            }
            w6.h(strD);
        }
        z7 z7VarA = z7.a(strD);
        String str3 = z7VarA.f199965f;
        if (str3 != null) {
            String strK = e8.k(str3, false, false);
            if (!str3.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        if (z17) {
            z7 z7VarA2 = z7.a(str);
            String str4 = z7VarA2.f199965f;
            if (str4 != null) {
                String strK2 = e8.k(str4, false, false);
                if (!str4.equals(strK2)) {
                    z7VarA2 = new z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
                }
            }
            if (!w6.y(z7VarA2.toString(), z7VarA.toString(), true)) {
                m2.s("MicroMsg.WAGameJsApiScreenRecorderBase", "hy: rename failed!", null);
                return null;
            }
        } else if (w6.d(str, strD, false) <= 0) {
            m2.s("MicroMsg.WAGameJsApiScreenRecorderBase", "hy: copy failed!", null);
            return null;
        }
        return new c(this, strD, "wxfile://clientdata/" + str2, null);
    }
}
