package u61;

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
import org.json.JSONObject;
import p31.q0;

/* loaded from: classes6.dex */
public abstract class k extends com.tencent.mm.plugin.appbrand.jsapi.f {
    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        c0 c0Var = (c0) lVar;
        if (c0Var.p0() == null) {
            m2.e("MicroMsg.GameRecord.JsApiScreenRecorderBase", "hy: no page context", null);
        } else if (jSONObject == null) {
            c0Var.a(i16, o("fail:data is null or nil"));
        } else {
            F(c0Var, jSONObject, i16);
        }
    }

    public j C(c0 c0Var, String str, boolean z16) {
        String strD = D(c0Var, str);
        if (strD == null) {
            m2.e("MicroMsg.GameRecord.JsApiScreenRecorderBase", "hy: can not generate!", null);
            return null;
        }
        m2.j("MicroMsg.GameRecord.JsApiScreenRecorderBase", "hy: creating file: %s", strD);
        if (w6.k(strD)) {
            m2.s("MicroMsg.GameRecord.JsApiScreenRecorderBase", "hy: file already exists, auto delete: %b", Boolean.valueOf(z16));
            if (!z16) {
                return null;
            }
            w6.h(strD);
        }
        r6 r6Var = new r6(z7.a(strD));
        w6.v(w6.s(strD));
        try {
            if (!r6Var.k()) {
                m2.s("MicroMsg.GameRecord.JsApiScreenRecorderBase", "hy: create file failed!", null);
                return null;
            }
            return new j(this, r6Var.o(), "wxfile://clientdata/" + str, null);
        } catch (IOException e16) {
            m2.n("MicroMsg.GameRecord.JsApiScreenRecorderBase", e16, "hy: create file failed!", new Object[0]);
            return null;
        }
    }

    public final String D(c0 c0Var, String str) {
        if (c0Var == null || x8.K0(str)) {
            Object[] objArr = new Object[2];
            objArr[0] = Boolean.valueOf(c0Var == null);
            objArr[1] = str;
            m2.s("MicroMsg.GameRecord.JsApiScreenRecorderBase", "hy: param error %b, %s", objArr);
            return null;
        }
        f2 f2Var = (f2) c0Var.getFileSystem();
        if (f2Var == null) {
            m2.s("MicroMsg.GameRecord.JsApiScreenRecorderBase", "hy: fs is null", null);
            return null;
        }
        String strConcat = ((i3) f2Var.a("wxfile://clientdata")).f71817d;
        if (!strConcat.endsWith("/")) {
            strConcat = strConcat.concat("/");
        }
        r6 r6Var = new r6(strConcat + ".nomedia");
        if (!r6Var.m()) {
            m2.j("MicroMsg.GameRecord.JsApiScreenRecorderBase", "hy: no nomedia file. trigger new", null);
            try {
                r6Var.k();
            } catch (IOException e16) {
                m2.n("MicroMsg.GameRecord.JsApiScreenRecorderBase", e16, "hy: create no media file failed!", new Object[0]);
            }
        }
        return strConcat + str;
    }

    public q0 E(c0 c0Var) {
        return q0.b("1234", c0Var);
    }

    public abstract void F(c0 c0Var, JSONObject jSONObject, int i16);

    public j G(c0 c0Var, String str, String str2, boolean z16, boolean z17) {
        m2.j("MicroMsg.GameRecord.JsApiScreenRecorderBase", "hy: request saveFileToClientData: %s, %b, %b", str, Boolean.valueOf(z16), Boolean.valueOf(z17));
        if (!w6.k(str)) {
            m2.s("MicroMsg.GameRecord.JsApiScreenRecorderBase", "hy: src file not exists!", null);
            return null;
        }
        String strD = D(c0Var, str2);
        if (strD == null) {
            m2.s("MicroMsg.GameRecord.JsApiScreenRecorderBase", "hy: can not generate dest file!", null);
            return null;
        }
        if (w6.k(strD)) {
            m2.s("MicroMsg.GameRecord.JsApiScreenRecorderBase", "hy: file already exists, auto delete: %b", Boolean.valueOf(z16));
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
            if (!w6.w(z7VarA2.toString(), z7VarA.toString())) {
                m2.s("MicroMsg.GameRecord.JsApiScreenRecorderBase", "hy: rename failed!", null);
                return null;
            }
        } else if (w6.d(str, strD, false) <= 0) {
            m2.s("MicroMsg.GameRecord.JsApiScreenRecorderBase", "hy: copy failed!", null);
            return null;
        }
        return new j(this, strD, "wxfile://clientdata/" + str2, null);
    }
}
