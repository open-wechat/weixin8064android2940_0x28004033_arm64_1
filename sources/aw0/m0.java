package aw0;

import com.tencent.mm.sdk.platformtools.x8;
import java.io.ByteArrayOutputStream;

/* loaded from: classes7.dex */
public class m0 implements dm.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0 f9812d;

    public m0(p0 p0Var) {
        this.f9812d = p0Var;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        int i17;
        p0 p0Var = this.f9812d;
        if (i16 == -21006) {
            p0Var.M();
            String str2 = p0Var.f9872o;
            return 0;
        }
        if (i16 != 0) {
            b3.H(p0Var.f9866f);
            p0Var.f9864d.onSceneEnd(3, i16, "", p0Var);
            return 0;
        }
        p0Var.f9870m = b3.g(p0Var.f9866f);
        t2 t2Var = p0Var.f9870m;
        if (t2Var == null || t2Var.f9972i == 113) {
            int i18 = t2Var == null ? -1 : t2Var.f9972i;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneDownloadVideo", "%s upload video info is null or has paused, status:%d", p0Var.M(), Integer.valueOf(i18));
            p0Var.L();
            p0Var.f9864d.onSceneEnd(3, i16, "upload video info is null or has paused, status" + i18, p0Var);
            return 0;
        }
        if (fVar != null) {
            long j16 = fVar.field_finishedLength;
            if (j16 == p0Var.f9874q) {
                return 0;
            }
            if (t2Var.f9968e > j16 && !p0Var.f9868h) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneDownloadVideo", "%s cdnEndProc error oldpos:%d newpos:%d", p0Var.M(), Integer.valueOf(p0Var.f9870m.f9968e), Long.valueOf(fVar.field_finishedLength));
                b3.H(p0Var.f9866f);
                p0Var.f9864d.onSceneEnd(3, i16, "", p0Var);
                return 0;
            }
            t2Var.f9974k = x8.i1();
            t2 t2Var2 = p0Var.f9870m;
            long j17 = t2Var2.f9968e;
            long j18 = fVar.field_finishedLength;
            if (j17 < j18) {
                t2Var2.f9968e = (int) j18;
                i17 = 1040;
            } else {
                i17 = 1024;
            }
            t2Var2.U = i17;
            b3.R(t2Var2);
            p0Var.M();
            String str3 = p0Var.f9872o;
            return 0;
        }
        if (gVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneDownloadVideo", "%s cdntra sceneResult.retCode:%d useTime:%d ", p0Var.M(), Integer.valueOf(gVar.field_retCode), Long.valueOf(System.currentTimeMillis() - p0Var.f9880w));
            dm.n nVar = p0Var.f9871n;
            p0Var.getClass();
            if (nVar == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneDownloadVideo", "it had not task info or scene Result, don't report.", null);
            } else if (nVar.field_smallVideoFlag == 1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneDownloadVideo", "it download short video, don't report.", null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneDownloadVideo", "%s sceneResult.field_recvedBytes %d, time [%d, %d]", p0Var.M(), Long.valueOf(gVar.field_recvedBytes), Long.valueOf(gVar.field_startTime), Long.valueOf(gVar.field_endTime));
                m2.ga().p(null, gVar, nVar, true);
            }
            if (gVar.field_retCode != 0) {
                b3.H(p0Var.f9866f);
                if (p0Var.f9868h) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 13L, 1L, false);
                }
                if (p0Var.f9869i) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 252L, 1L, false);
                }
                p0Var.f9864d.onSceneEnd(3, gVar.field_retCode, "", p0Var);
            } else {
                if (p0Var.f9868h) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 12L, 1L, false);
                }
                if (p0Var.f9869i) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 137L, 1L, false);
                }
                p0Var.K((int) gVar.field_fileLength);
            }
            b.a(p0Var.f9870m, 1);
            p0Var.f9871n = null;
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return null;
    }
}
