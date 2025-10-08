package rb0;

import com.tencent.cso.CsoLoader;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.u6;
import com.tencent.mm.vfs.y6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.io.ByteArrayOutputStream;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONException;
import org.json.JSONObject;
import vn.w0;
import wk5.i0;

/* loaded from: classes6.dex */
public final class t {

    /* renamed from: b */
    public static boolean f343910b = false;

    /* renamed from: c */
    public static boolean f343911c = false;

    /* renamed from: e */
    public static boolean f343913e = false;

    /* renamed from: f */
    public static String f343914f = "";

    /* renamed from: g */
    public static String f343915g = "";

    /* renamed from: a */
    public static final t f343909a = new t();

    /* renamed from: d */
    public static final Object f343912d = new Object();

    public final void a(String str, r6 r6Var) {
        r6 r6Var2;
        u6 u6Var;
        synchronized (f343912d) {
            if (f343913e) {
                return;
            }
            f343913e = true;
            try {
                r6Var2 = new r6(str, r6Var.getName());
                u6Var = new u6(r6Var);
            } catch (Exception e16) {
                m2.e("MicroMsg.TLModuleManager", "copy failed %s", e16.getLocalizedMessage());
            }
            try {
                y6 y6Var = new y6(r6Var2);
                try {
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i16 = u6Var.read(bArr);
                        if (i16 <= 0) {
                            break;
                        } else {
                            y6Var.write(bArr, 0, i16);
                        }
                    }
                    ai5.b.a(y6Var, null);
                    ai5.b.a(u6Var, null);
                    String name = r6Var.getName();
                    kotlin.jvm.internal.o.f(name, "getName(...)");
                    if (i0.l(name, "comm.img", false)) {
                        f343911c = true;
                    }
                    f343913e = false;
                } finally {
                }
            } finally {
            }
        }
    }

    public final String b(String str, String str2) {
        if (str == null || str.length() == 0) {
            return "";
        }
        if (str2 == null || str2.length() == 0) {
            return "";
        }
        synchronized (f343912d) {
            if (f343913e) {
                return "";
            }
            r6 r6Var = new r6(z7.a(str));
            if (!r6Var.m()) {
                m2.e("MicroMsg.TLModuleManager", "enc file not exist", null);
                return "";
            }
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                u6 u6Var = new u6(r6Var);
                try {
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i16 = u6Var.read(bArr);
                        if (i16 == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, i16);
                    }
                    ai5.b.a(u6Var, null);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    if (byteArray == null) {
                        byteArray = "".getBytes(wk5.c.f393260a);
                        kotlin.jvm.internal.o.f(byteArray, "getBytes(...)");
                    }
                    if (byteArray.length < 16) {
                        return "";
                    }
                    byte[] bArrP = ph5.v.p(byteArray, 0, 16);
                    byte[] bArrP2 = ph5.v.p(byteArray, 16, byteArray.length);
                    byte[] bArrP3 = ph5.v.p(bArrP, 0, 16);
                    Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                    cipher.init(2, new SecretKeySpec(bArrP, "AES"), new IvParameterSpec(bArrP3));
                    byte[] bArrDoFinal = cipher.doFinal(bArrP2);
                    r6 r6Var2 = new r6(z7.a(str2));
                    y6 y6Var = new y6(r6Var2);
                    try {
                        y6Var.write(bArrDoFinal);
                        ai5.b.a(y6Var, null);
                        m2.e("MicroMsg.TLModuleManager", "dec suc", null);
                        String strO = r6Var2.o();
                        kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
                        return strO;
                    } catch (Throwable th6) {
                        try {
                            throw th6;
                        } catch (Throwable th7) {
                            ai5.b.a(y6Var, th6);
                            throw th7;
                        }
                    }
                } catch (Throwable th8) {
                    try {
                        throw th8;
                    } catch (Throwable th9) {
                        ai5.b.a(u6Var, th8);
                        throw th9;
                    }
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.TLModuleManager", "dec failed: %s", e16.getLocalizedMessage());
                return "";
            }
        }
    }

    public final void c(String str) {
        if (str.length() == 0) {
            return;
        }
        z7 z7VarA = z7.a(str);
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        if (z2VarO.a()) {
            z2VarO.f199952a.e(z2VarO.f199953b);
        }
    }

    public final String d(String str) {
        return str + '/' + (w0.q() ? "anops.en64.img" : "anops.en32.img");
    }

    public final void e(String str, r6 r6Var, String str2) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        sb6.append('/');
        String name = r6Var.getName();
        kotlin.jvm.internal.o.f(name, "getName(...)");
        sb6.append(i0.r(name, "up.img", ".so", false));
        String strB = b(r6Var.o(), sb6.toString());
        String strO = r6Var.o();
        kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
        c(strO);
        if (strB.length() == 0) {
            f(str2 + " load fail");
            return;
        }
        CsoLoader csoLoader = CsoLoader.f27464a;
        CsoLoader.h(strB);
        c(strB);
        String error = str2 + " load success";
        kotlin.jvm.internal.o.g(error, "error");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("TPInfo", error);
        new mf4.a("MicroMsg.TLModuleManager", jSONObject.toString()).j().K(s.f343908a);
    }

    public final void f(String error) throws JSONException {
        kotlin.jvm.internal.o.g(error, "error");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("TPError", error);
        new mf4.a("MicroMsg.TLModuleManager", jSONObject.toString()).j().K(r.f343907a);
    }
}
