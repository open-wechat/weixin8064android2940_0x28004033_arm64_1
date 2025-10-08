package tv1;

import com.tencent.mm.plugin.exdevice.model.l3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.vfs.r6;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import nt0.w1;
import rg0.j1;

/* loaded from: classes7.dex */
public class b implements dm.j {

    /* renamed from: d */
    public String f367154d = null;

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        if (gVar == null || !str.equals(this.f367154d)) {
            return 0;
        }
        if (i16 != 0 || gVar.field_retCode != 0) {
            m2.s("MicroMsg.ExdevicePictureUploader", "hy: transfer done, fail", null);
            return 0;
        }
        m2.j("MicroMsg.ExdevicePictureUploader", "transfer done, mediaid=%s, completeInfo=%s", str, gVar.toString());
        vv1.a aVar = new vv1.a();
        aVar.field_championUrl = gVar.field_fileUrl;
        aVar.field_username = w1.s();
        String str2 = aVar.field_championUrl;
        if (!x8.K0(str2) && !"#".equals(str2)) {
            char[] cArr = z2.f182641a;
            String strB = z2.b(str2.getBytes());
            r6 r6Var = new r6(c.f367155a);
            if (!r6Var.m() || !r6Var.w()) {
                r6Var.H();
            }
            r6 r6Var2 = new r6(r6Var, strB);
            if (r6Var2.m()) {
                r6Var2.o();
            } else {
                try {
                    r6Var2.k();
                } catch (IOException e16) {
                    e16.toString();
                }
                j1.e().j(new a(str2, r6Var2));
            }
        }
        l3.aa().G0(aVar, true);
        uv1.c cVarKa = l3.Ka();
        String str3 = aVar.field_championUrl;
        String str4 = aVar.field_championMotto;
        cVarKa.getClass();
        j1.n().f345592b.g(new p(str3, str4));
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return null;
    }
}
