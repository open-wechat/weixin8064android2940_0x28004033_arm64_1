package oh3;

import android.graphics.Bitmap;
import com.tencent.mm.R;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import nt0.n8;

/* loaded from: classes6.dex */
public class i2 implements yy0.o0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f319713a;

    /* renamed from: b, reason: collision with root package name */
    public final String f319714b;

    /* renamed from: c, reason: collision with root package name */
    public final int f319715c;

    /* renamed from: d, reason: collision with root package name */
    public final int f319716d;

    public i2(String str, String str2, int i16, int i17) {
        this.f319713a = str;
        this.f319714b = str2;
        this.f319715c = i16;
        this.f319716d = i17;
        z7 z7VarA = z7.a(n8.b().f() + "web/");
        String str3 = z7VarA.f199965f;
        if (str3 != null) {
            String strK = e8.k(str3, false, false);
            if (!str3.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
        if (z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false) {
            return;
        }
        com.tencent.mm.vfs.z2 z2VarO2 = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, z2VarO);
        if (z2VarO2.a()) {
            z2VarO2.f199952a.t(z2VarO2.f199953b);
        }
    }

    @Override // yy0.o0
    public boolean a() {
        return true;
    }

    @Override // yy0.o0
    public void b(yy0.m0 m0Var, String str) {
    }

    @Override // yy0.o0
    public yy0.n0 c() {
        return null;
    }

    @Override // yy0.o0
    public String d() {
        return this.f319713a;
    }

    @Override // yy0.o0
    public String e() {
        return this.f319713a;
    }

    @Override // yy0.o0
    public Bitmap f() {
        return com.tencent.mm.graphics.e.e(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources(), R.drawable.bkt);
    }

    @Override // yy0.o0
    public void g() {
    }

    @Override // yy0.o0
    public String h() {
        return this.f319714b;
    }

    @Override // yy0.o0
    public boolean i() {
        return false;
    }

    @Override // yy0.o0
    public void j(String str, boolean z16) {
    }

    @Override // yy0.o0
    public Bitmap k(Bitmap bitmap, yy0.m0 m0Var, String str) throws IllegalAccessException, NoSuchMethodException, SecurityException, IOException, IllegalArgumentException, InvocationTargetException {
        int i16;
        if (yy0.m0.NET == m0Var) {
            try {
                int i17 = this.f319715c;
                if (i17 > 0 && (i16 = this.f319716d) > 0) {
                    bitmap = com.tencent.mm.sdk.platformtools.x.f0(bitmap, i17, i16, true);
                }
                r6 r6Var = new r6(l());
                r6Var.k();
                OutputStream outputStreamI = null;
                try {
                    try {
                        outputStreamI = w6.I(r6Var);
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, outputStreamI);
                        outputStreamI.flush();
                    } catch (FileNotFoundException e16) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FavGetPicStrategy", e16, "", new Object[0]);
                        if (outputStreamI != null) {
                        }
                    }
                    outputStreamI.close();
                } finally {
                }
            } catch (IOException e17) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FavGetPicStrategy", e17, "", new Object[0]);
            }
        }
        return bitmap;
    }

    @Override // yy0.o0
    public String l() {
        return n8.b().f() + "web/" + rj.k.g(this.f319714b.getBytes());
    }
}
