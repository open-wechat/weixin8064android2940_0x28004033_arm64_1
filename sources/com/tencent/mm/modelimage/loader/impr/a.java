package com.tencent.mm.modelimage.loader.impr;

import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.b3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import rj.k;

/* loaded from: classes6.dex */
public class a implements xu0.b {

    /* renamed from: a */
    public xu0.g f66975a;

    public boolean a(String str, wu0.g gVar) {
        String strC = c(str, gVar);
        if (strC == null) {
            return false;
        }
        z7 z7VarA = z7.a(strC);
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        return z2VarO.a() && z2VarO.f199952a.e(z2VarO.f199953b);
    }

    public InputStream b(String str, wu0.g gVar) {
        try {
            String strC = c(str, gVar);
            if (strC == null) {
                return null;
            }
            return w6.F(strC);
        } catch (FileNotFoundException unused) {
            return null;
        }
    }

    public final String c(String str, wu0.g gVar) {
        String string = gVar.f417310e;
        if ((string == null || string.length() == 0) && (string = gVar.f417311f) != null && string.length() != 0) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(string);
            sb6.append("/");
            ((e) this.f66975a).getClass();
            sb6.append(!x8.K0(str) ? k.g(str.getBytes()) : null);
            string = sb6.toString();
        }
        if (gVar.f417307b && x8.K0(string)) {
            StringBuilder sb7 = new StringBuilder();
            String str2 = bv0.b.f18227a;
            StringBuilder sb8 = new StringBuilder();
            String str3 = bv0.b.f18227a;
            sb8.append(str3);
            sb8.append("/");
            sb8.append(new SimpleDateFormat("yyyyMMdd").format(new Date(System.currentTimeMillis())));
            String string2 = sb8.toString();
            z7 z7VarA = z7.a(str3);
            String str4 = z7VarA.f199965f;
            if (str4 != null) {
                String strK = e8.k(str4, false, false);
                if (!str4.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            b3 b3Var = a3.f199467a;
            z2 z2VarO = b3Var.o(z7VarA, null);
            if (!(z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false)) {
                z2 z2VarO2 = b3Var.o(z7VarA, z2VarO);
                if (z2VarO2.a()) {
                    z2VarO2.f199952a.t(z2VarO2.f199953b);
                }
            }
            sb7.append(string2);
            sb7.append("/");
            ((e) this.f66975a).getClass();
            sb7.append(!x8.K0(str) ? k.g(str.getBytes()) : null);
            string = sb7.toString();
        }
        if (string == null || string.length() == 0) {
            return null;
        }
        return string;
    }

    public boolean d(String str, byte[] bArr, wu0.g gVar) {
        String strC = c(str, gVar);
        if (strC == null) {
            return false;
        }
        r6 r6VarR = new r6(z7.a(strC)).r();
        if (r6VarR != null && !r6VarR.m()) {
            r6VarR.H();
        }
        r6 r6Var = new r6(z7.a(strC));
        if (!r6Var.m()) {
            try {
                r6Var.k();
            } catch (Exception e16) {
                boolean z16 = x8.f182599a;
                m2.j("MicroMsg.imageloader.DefaultImageDiskCache", c4.c(e16), null);
            }
        }
        if (bArr != null && w6.T(strC, bArr, 0, bArr.length) < 0) {
            return false;
        }
        m2.j("MicroMsg.Mv.ImageLoader", "save image to disk success url:%s filePath:%s", str, strC);
        return true;
    }
}
