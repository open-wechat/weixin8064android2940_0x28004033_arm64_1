package aw0;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z7;
import java.io.IOException;

/* loaded from: classes7.dex */
public class e3 implements com.tencent.mm.modelbase.i1 {
    @Override // com.tencent.mm.modelbase.t0
    public void S6(com.tencent.mm.modelbase.r0 r0Var) {
        i8 i8Var = r0Var.f66658a;
        if (i8Var == null) {
            return;
        }
        b3.e(i8Var.I0(), i8Var);
    }

    public int b(int i16, dm.g gVar, long j16, t2 t2Var, String str, String str2, int i17, String str3, long j17) {
        t2 t2VarG;
        if (i16 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VideoMsgExtension", "getThumbByCdn failed. startRet:%d msgSvrId:%d user:%s thumbUrl:%s thumbPath:%s", Integer.valueOf(i16), Long.valueOf(j16), t2Var.h(), str2, str);
            return i16;
        }
        if (gVar == null) {
            return 0;
        }
        int i18 = gVar.field_retCode;
        if (i18 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VideoMsgExtension", "getThumbByCdn failed. sceneResult.field_retCode:%d msgSvrId:%d user:%s thumbUrl:%s thumbPath:%s", Integer.valueOf(i18), Long.valueOf(j16), t2Var.h(), str2, str);
        } else {
            z7 z7VarA = z7.a(str);
            String str4 = z7VarA.f199965f;
            if (str4 != null) {
                String strK = e8.k(str4, false, false);
                if (!str4.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            z7 z7VarA2 = z7.a(str3);
            String str5 = z7VarA2.f199965f;
            if (str5 != null) {
                String strK2 = e8.k(str5, false, false);
                if (!str5.equals(strK2)) {
                    z7VarA2 = new z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
                }
            }
            com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA2, null);
            com.tencent.mm.vfs.z2 z2VarO2 = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
            if (z2VarO.a() && z2VarO2.a()) {
                try {
                    z2VarO2.f199952a.v(z2VarO2.f199953b, z2VarO.f199952a, z2VarO.f199953b);
                } catch (IOException unused) {
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoMsgExtension", "getThumbByCdn succ. msgSvrId:%d user:%s thumbUrl:%s thumbPath:%s", Long.valueOf(j16), t2Var.h(), str2, str);
            if (t2Var.f9987x == 3) {
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var.idkeyStat(198L, 6L, i17, false);
                g0Var.idkeyStat(198L, 7L, 1L, false);
                g0Var.idkeyStat(198L, com.tencent.mm.storage.d3.E4(t2Var.h()) ? 9L : 8L, 1L, false);
            } else {
                com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var2.idkeyStat(198L, 11L, i17, false);
                g0Var2.idkeyStat(198L, 12L, 1L, false);
                g0Var2.idkeyStat(198L, com.tencent.mm.storage.d3.E4(t2Var.h()) ? 14L : 13L, 1L, false);
            }
        }
        u2 u2VarYa = m2.ya();
        String strD = t2Var.d();
        hb0.r0 r0Var = hb0.r0.NORMAL;
        u2VarYa.getClass();
        if (!x8.K0(strD) && (t2VarG = u2VarYa.g(strD)) != null) {
            hb0.p0 p0Var = new hb0.p0(t2VarG.d(), hb0.q0.UPDATE, r0Var, t2VarG.f9987x, t2VarG.f9988y);
            ht4.t0 t0Var = u2VarYa.f10017b;
            t0Var.d(p0Var);
            t0Var.c();
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:225:0x084d  */
    @Override // com.tencent.mm.modelbase.t0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.modelbase.q0 v5(com.tencent.mm.modelbase.p0 r42) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2327
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: aw0.e3.v5(com.tencent.mm.modelbase.p0):com.tencent.mm.modelbase.q0");
    }
}
