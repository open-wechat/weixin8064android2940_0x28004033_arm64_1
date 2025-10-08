package le3;

import com.tencent.mm.app.x2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;

/* loaded from: classes6.dex */
public class x implements x2 {

    /* renamed from: a */
    public final /* synthetic */ boolean f298012a;

    public x(boolean z16) {
        this.f298012a = z16;
    }

    @Override // com.tencent.mm.app.x2
    public void a(String str) {
        d(str);
    }

    @Override // com.tencent.mm.app.x2
    public void b(int i16, String str) {
        m2.j(d0.f297984d, "Upload canceled(%s, %s)", Integer.valueOf(i16), str);
    }

    @Override // com.tencent.mm.app.x2
    public void c(String str, int i16, long j16, long j17) {
        if (i16 == 100) {
            d(str);
        }
    }

    public final void d(String str) {
        if (str == null || !this.f298012a) {
            return;
        }
        z7 z7VarA = z7.a(str);
        boolean z16 = false;
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        if (z2VarO.a() && z2VarO.f199952a.e(z2VarO.f199953b)) {
            z16 = true;
        }
        m2.j(d0.f297984d, "Delete file %s, res: %s", str, Boolean.valueOf(z16));
    }
}
