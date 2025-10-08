package im2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.ByteArrayOutputStream;

/* loaded from: classes7.dex */
public final class f0 implements dm.j {

    /* renamed from: d */
    public final /* synthetic */ g0 f270964d;

    public f0(g0 g0Var) {
        this.f270964d = g0Var;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        String string;
        Object[] objArr = new Object[3];
        objArr[0] = str;
        objArr[1] = Integer.valueOf(i16);
        if (gVar == null || (string = gVar.toString()) == null) {
            string = "null";
        }
        objArr[2] = string;
        m2.j("Finder.UploadActivityCoverTask", "on cdn callback mediaId = %s, startRet = %d, sceneResult %s", objArr);
        g0 g0Var = this.f270964d;
        if (i16 != 0) {
            m2.e("Finder.UploadActivityCoverTask", "start failed : %d, media id is :%s", Integer.valueOf(i16), str);
            if (i16 != -21005) {
                g0Var.b(pj0.u.f327775g);
            }
            return 0;
        }
        if (!x8.K0(str) && gVar != null) {
            m2.j("Finder.UploadActivityCoverTask", "retCode %d, fileId %s, url %s", Integer.valueOf(gVar.field_retCode), gVar.field_fileId, gVar.field_fileUrl);
            if (gVar.field_retCode != 0) {
                g0Var.b(pj0.u.f327775g);
                return 0;
            }
            String field_fileUrl = gVar.field_fileUrl;
            kotlin.jvm.internal.o.f(field_fileUrl, "field_fileUrl");
            g0Var.getClass();
            g0Var.f270967g = field_fileUrl;
            g0Var.b(pj0.u.f327774f);
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return null;
    }
}
