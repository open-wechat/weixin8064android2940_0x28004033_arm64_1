package im2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.ByteArrayOutputStream;

/* loaded from: classes9.dex */
public final class m0 implements dm.j {

    /* renamed from: d */
    public final /* synthetic */ n0 f271006d;

    public m0(n0 n0Var) {
        this.f271006d = n0Var;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        String string;
        n0 n0Var = this.f271006d;
        String str2 = n0Var.f271008g;
        Object[] objArr = new Object[3];
        objArr[0] = str;
        objArr[1] = Integer.valueOf(i16);
        if (gVar == null || (string = gVar.toString()) == null) {
            string = "null";
        }
        objArr[2] = string;
        m2.j(str2, "on cdn callback mediaId = %s, startRet = %d, sceneResult %s", objArr);
        if (i16 != 0) {
            m2.e(n0Var.f271008g, "start failed : %d, media id is :%s", Integer.valueOf(i16), str);
            if (i16 != -21005) {
                n0Var.b(pj0.u.f327775g);
            }
            return 0;
        }
        if (!x8.K0(str) && gVar != null) {
            m2.j(n0Var.f271008g, "retCode %d, fileId %s, url %s", Integer.valueOf(gVar.field_retCode), gVar.field_fileId, gVar.field_fileUrl);
            if (gVar.field_retCode != 0) {
                n0Var.b(pj0.u.f327775g);
            } else {
                String field_fileUrl = gVar.field_fileUrl;
                kotlin.jvm.internal.o.f(field_fileUrl, "field_fileUrl");
                n0Var.getClass();
                n0Var.f271009h = field_fileUrl;
                String field_thumbUrl = gVar.field_thumbUrl;
                kotlin.jvm.internal.o.f(field_thumbUrl, "field_thumbUrl");
                n0Var.getClass();
                n0Var.getClass();
                n0Var.b(pj0.u.f327774f);
            }
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return null;
    }
}
