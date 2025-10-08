package im2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.ByteArrayOutputStream;

/* loaded from: classes9.dex */
public final class o0 implements dm.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0 f271011d;

    public o0(p0 p0Var) {
        this.f271011d = p0Var;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        String string;
        p0 p0Var = this.f271011d;
        String str2 = p0Var.f271013g;
        Object[] objArr = new Object[3];
        objArr[0] = str;
        objArr[1] = Integer.valueOf(i16);
        if (gVar == null || (string = gVar.toString()) == null) {
            string = "null";
        }
        objArr[2] = string;
        m2.j(str2, "on cdn callback mediaId = %s, startRet = %d, sceneResult %s", objArr);
        if (i16 != 0) {
            m2.e(p0Var.f271013g, "start failed : %d, media id is :%s", Integer.valueOf(i16), str);
            if (i16 != -21005) {
                p0Var.b(pj0.u.f327775g);
            }
            return 0;
        }
        if (!x8.K0(str) && gVar != null) {
            m2.j(p0Var.f271013g, "retCode %d, fileId %s, url %s", Integer.valueOf(gVar.field_retCode), gVar.field_fileId, gVar.field_fileUrl);
            if (gVar.field_retCode != 0) {
                p0Var.b(pj0.u.f327775g);
                return 0;
            }
            String field_fileUrl = gVar.field_fileUrl;
            kotlin.jvm.internal.o.f(field_fileUrl, "field_fileUrl");
            p0Var.getClass();
            p0Var.f271014h = field_fileUrl;
            p0Var.b(pj0.u.f327774f);
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return null;
    }
}
