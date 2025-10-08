package rz1;

import com.tencent.mm.autogen.mmdata.rpt.FaceFlashLogPayStruct;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.io.ByteArrayOutputStream;
import rg0.j1;

/* loaded from: classes13.dex */
public class c0 implements dm.j {

    /* renamed from: d, reason: collision with root package name */
    public final String f351071d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d0 f351072e;

    public c0(d0 d0Var, String str, String str2, y yVar) {
        this.f351072e = d0Var;
        this.f351071d = str;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        m2.j("MicroMsg.FaceCheckVideoRecordMgr", "hy: sceneResult.field_retCode == 0 cdntra cdnCallback clientid:%s startRet:%d proginfo:[%s] res:[%s]", str, Integer.valueOf(i16), fVar, gVar);
        int i17 = gVar == null ? -1 : gVar.field_retCode;
        lq2.c.c().f53419i = i17;
        FaceFlashLogPayStruct faceFlashLogPayStructC = lq2.c.c();
        long jCurrentTimeMillis = System.currentTimeMillis();
        d0 d0Var = this.f351072e;
        faceFlashLogPayStructC.f53421k = jCurrentTimeMillis - d0Var.f351080h;
        lq2.c.k("rspCdn", Integer.valueOf(i17));
        String str2 = this.f351071d;
        if (gVar != null && gVar.field_retCode == 0) {
            m2.j("MicroMsg.FaceCheckVideoRecordMgr", "hy: upload video done. now upload", null);
            String str3 = gVar.field_fileId;
            String str4 = gVar.field_aesKey;
            b0 b0Var = d0Var.f351078f;
            if (b0Var != null) {
                byte[] bArr = d0Var.f351079g;
                m2.j("MicroMsg.FaceCheckActionMgr", "onUploadFinish, fileName: %s, fileId: %s, aesKey: %s", str2, str2, str3, str4);
                g0.INSTANCE.idkeyStat(917L, 50L, 1L, false);
                u uVar = ((r) b0Var).f351106a.f351110g;
                m2.j("MicroMsg.FaceCheckActionMgr", "requestCheckAction, fileName: %s, fileId: %s, aesKey: %s needSignContract:%s ", str2, str3, str4, Boolean.valueOf(uVar.f351130z));
                lq2.c.j("reqVerify");
                qz1.c cVar = new qz1.c(uVar.f351118n, uVar.f351119o, uVar.f351120p, str3, str4, uVar.f351113f, uVar.f351121q, uVar.f351114g, bArr, uVar.f351130z, 1, 0L, 0.0d, 0.0d, uVar.A);
                j1.d().a(2726, uVar);
                j1.d().g(cVar);
            }
        } else {
            if (gVar != null) {
                m2.s("MicroMsg.FaceCheckVideoRecordMgr", "hy: upload video cdntra cdnCallback clientid:%s startRet:%d proginfo:[%s] res:[%s]", str, Integer.valueOf(i16), fVar, gVar);
                w6.h(str2);
                g0.INSTANCE.idkeyStat(917L, 51L, 1L, false);
                b0 b0Var2 = d0Var.f351078f;
                if (b0Var2 != null) {
                    ((r) b0Var2).a();
                }
                return 0;
            }
            if (i16 != 0) {
                m2.s("MicroMsg.FaceCheckVideoRecordMgr", "hy: upload video start error!; cdntra cdnCallback clientid:%s startRet:%d proginfo:[%s] res:[%s]", str, Integer.valueOf(i16), fVar, gVar);
                g0.INSTANCE.idkeyStat(917L, 51L, 1L, false);
                w6.h(str2);
                b0 b0Var3 = d0Var.f351078f;
                if (b0Var3 != null) {
                    ((r) b0Var3).a();
                }
            }
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return new byte[0];
    }
}
