package ua4;

import bv4.n0;
import com.tencent.mm.plugin.downloader.model.r0;
import com.tencent.mm.plugin.downloader.model.t0;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import gx.v1;
import iw1.d0;
import iw1.e0;
import kotlin.jvm.internal.o;
import oy1.e;
import ph5.c0;
import tq4.lf;

/* loaded from: classes9.dex */
public final class c {

    /* renamed from: a */
    public static final c f371688a = new c();

    /* renamed from: b */
    public static final String f371689b;

    /* renamed from: c */
    public static final String f371690c;

    static {
        String str = vj0.b.Y() + "app_vibrate";
        f371689b = str;
        f371690c = str + '/';
    }

    public static final boolean a() {
        return c0.i("OPPO-PFCM00", "OPPO-PEEM00", "OPPO-PEUM00", "OPPO-PEYM00", "OPPO-PFUM10", "vivo-V2133A", "vivo-V2162A", "vivo-V2121A", "vivo-V2111A", "vivo-V2069A", "vivo-V2046A", "vivo-V2055A", "vivo-V2130A").contains(lf.f366623d);
    }

    public static final boolean b(lm3.a vibrateDescInfo) {
        r6 r6Var;
        o.g(vibrateDescInfo, "vibrateDescInfo");
        if (o.b(vibrateDescInfo.f298766a, "phonering.HE")) {
            r6Var = new r6(z7.a(f()));
        } else {
            r6Var = new r6(f371690c + vibrateDescInfo.f298767b + ".HE");
        }
        return (a() ? false : ((e) ((e0) n0.c(e0.class))).Na(d0.clicfg_ringtone_preview_can_vibrate, true)) && r6Var.m();
    }

    public static final String e(String url, String fileName, boolean z16) {
        o.g(url, "url");
        o.g(fileName, "fileName");
        if (o.b(url, "phonering.HE")) {
            return f();
        }
        StringBuilder sb6 = new StringBuilder();
        String str = f371690c;
        sb6.append(str);
        sb6.append(fileName);
        sb6.append(".HE");
        z7 z7VarA = z7.a(sb6.toString());
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        boolean zB = !z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b);
        c cVar = f371688a;
        if (!zB && z16) {
            cVar.d(url, fileName);
            return f();
        }
        z2 z2VarO2 = a3.f199467a.o(z7VarA, z2VarO);
        if (!(z2VarO2.a() ? z2VarO2.f199952a.B(z2VarO2.f199953b) : false) && !z16) {
            cVar.d(url, fileName);
        }
        String strO = new r6(str + fileName + ".HE").o();
        o.f(strO, "getAbsolutePath(...)");
        return strO;
    }

    public static final String f() {
        StringBuilder sb6 = new StringBuilder();
        String str = f371690c;
        sb6.append(str);
        sb6.append("phonering.HE");
        z7 z7VarA = z7.a(sb6.toString());
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        if (!(z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false)) {
            f371688a.c();
        }
        String strO = new r6(str + "phonering.HE").o();
        o.f(strO, "getAbsolutePath(...)");
        return strO;
    }

    public final void c() {
        String str = f371690c;
        r6 r6Var = new r6(str);
        if (r6Var.x()) {
            r6Var.l();
        }
        if (!r6Var.m()) {
            r6Var.H();
        }
        System.currentTimeMillis();
        w6.c("assets:///phonering.HE", str + "phonering.HE");
        System.currentTimeMillis();
    }

    public final void d(String url, String fileName) {
        o.g(url, "url");
        o.g(fileName, "fileName");
        z7 z7VarA = z7.a(f371689b + url);
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
            c();
        }
        t0 t0Var = new t0(null);
        t0Var.f91797k = true;
        t0Var.f91793g = "vibrate_".concat(fileName);
        t0Var.f91787a = url;
        t0Var.f91792f = 0;
        t0Var.f91812z = f371690c + fileName + ".HE";
        t0Var.f91795i = false;
        t0Var.f91796j = false;
        t0Var.f91790d = fileName.concat(".HE");
        ((v1) ((hx.v1) n0.c(hx.v1.class))).getClass();
        r0.i().c(t0Var);
    }
}
