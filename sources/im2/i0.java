package im2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import g32.w5;
import java.io.ByteArrayOutputStream;
import java.util.List;
import rg0.j1;
import wq4.ms0;
import wq4.ta2;

/* loaded from: classes9.dex */
public final class i0 implements dm.j {

    /* renamed from: d */
    public final /* synthetic */ j0 f270975d;

    public i0(j0 j0Var) {
        this.f270975d = j0Var;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        String string;
        j0 j0Var = this.f270975d;
        String str2 = j0Var.f270985h;
        Object[] objArr = new Object[3];
        objArr[0] = str;
        objArr[1] = Integer.valueOf(i16);
        if (gVar == null || (string = gVar.toString()) == null) {
            string = "null";
        }
        objArr[2] = string;
        m2.j(str2, "on cdn callback mediaId = %s, startRet = %d, sceneResult %s", objArr);
        if (i16 != 0) {
            m2.e(j0Var.f270985h, "start failed : %d, media id is :%s", Integer.valueOf(i16), str);
            if (i16 != -21005) {
                j0.e(j0Var, "", false);
                j0Var.b(pj0.u.f327775g);
            }
            return 0;
        }
        if (!x8.K0(str) && gVar != null) {
            m2.j(j0Var.f270985h, "retCode %d, fileId %s, url %s", Integer.valueOf(gVar.field_retCode), gVar.field_fileId, gVar.field_fileUrl);
            if (gVar.field_retCode != 0) {
                j0.e(j0Var, "", false);
                j0Var.b(pj0.u.f327775g);
                return 0;
            }
            if (b32.h.f11556a.b(j0Var.f270984g) != null) {
                j1.u().d().x(y2.USERINFO_MY_FINDER_LOCAL_COVER_IMG_STRING_SYNC, gVar.field_fileUrl);
                ta2 ta2Var = new ta2();
                ta2Var.set(2, gVar.field_fileUrl);
                ms0 ms0Var = new ms0();
                ms0Var.set(0, 1);
                ms0Var.set(1, com.tencent.mm.protobuf.g.b(ta2Var.toByteArray()));
                List listC = ph5.b0.c(ms0Var);
                w5 w5Var = new w5(j0Var.f270984g, listC, false, 0, null, null, null, 124, null);
                j1.d().a(3870, new h0(j0Var, listC, gVar));
                j1.d().g(w5Var);
            }
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return null;
    }
}
