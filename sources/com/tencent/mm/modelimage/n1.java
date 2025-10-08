package com.tencent.mm.modelimage;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.modelbase.b3;
import com.tencent.mm.modelbase.u2;
import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import hu0.c3;
import java.io.ByteArrayOutputStream;
import r53.q3;
import wq4.cq;
import wq4.dq;
import wq4.kh6;
import wq4.lh6;

/* loaded from: classes7.dex */
public class n1 implements dm.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r1 f66997d;

    public n1(r1 r1Var) {
        this.f66997d = r1Var;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
        r1 r1Var = this.f66997d;
        kh6 kh6Var = (kh6) r1Var.f67052g.f66620a.f66594a;
        cq cqVar = new cq();
        cqVar.f396642d = kh6Var.f403133d.f406577d;
        cqVar.f396643e = kh6Var.f403134e.f406577d;
        cqVar.f396644f = kh6Var.f403135f.f406577d;
        cqVar.f396645g = kh6Var.B;
        cqVar.f396646h = kh6Var.C;
        cqVar.f396649n = r1Var.H;
        cqVar.f396650o = r1Var.f67048J;
        cqVar.f396651p = r1Var.I;
        cqVar.f396652q = null;
        cqVar.f396647i = kh6Var.f403142o;
        cqVar.f396657v = r1Var.f67058p;
        cqVar.A = kh6Var.f403132J;
        cqVar.D = kh6Var.M;
        cqVar.B = kh6Var.K;
        cqVar.C = kh6Var.L;
        cqVar.E = kh6Var.N;
        cqVar.F = kh6Var.R;
        cqVar.G = kh6Var.S;
        cqVar.I = 1;
        cqVar.H = kh6Var.T;
        cqVar.K = kh6Var.W;
        cqVar.M = kh6Var.Y;
        cqVar.L = kh6Var.X;
        e0 e0VarQ = r1Var.Q();
        String strBa = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(r1Var.f67066w, v55.t.f378974a.d(e0VarQ.l()), e0VarQ.f66880e, "", "");
        if (e0VarQ.f66883h == 1) {
            i8 i8VarCh = sn0.g0.ch(e0VarQ.f66889n, e0VarQ.f66891p);
            if (i8VarCh.getMsgId() > 0) {
                strBa = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Fa(i8VarCh, v55.w.f378982g, null, strBa, false);
            }
        }
        String str2 = strBa;
        c3.Ka().getClass();
        cqVar.f396659x = CdnLogic.calcFileCrc32(w6.i(str2, false));
        int i16 = e0VarQ.f66884i;
        cqVar.f396660y = i16;
        int i17 = r1Var.L;
        if (i16 <= 0) {
            cqVar.f396660y = i17 == 4 ? 2 : 1;
        }
        if (i17 == 1 || i17 == 2) {
            cqVar.f396661z = 1;
        } else if (i17 == 4) {
            cqVar.f396661z = 3;
        } else if (i17 != 6) {
            cqVar.f396661z = 2;
        } else {
            cqVar.f396661z = 5;
        }
        if (cqVar.f396660y == 3) {
            cqVar.f396661z = 4;
        }
        Object[] objArr = {str, Integer.valueOf(cqVar.f396645g), Integer.valueOf(cqVar.f396646h), cqVar.f396647i, cqVar.f396644f, cqVar.f396657v, Long.valueOf(r1Var.f67054i), Long.valueOf(r1Var.f67055m), e0VarQ.f66880e, str2, Integer.valueOf(cqVar.f396659x), Integer.valueOf(cqVar.f396660y), Integer.valueOf(cqVar.f396661z), Integer.valueOf(cqVar.I)};
        String str3 = r1Var.f67049d;
        com.tencent.mm.sdk.platformtools.m2.j(str3, "getCdnAuthInfo: mediaid:%s thumbwidth:%d, thumbheight:%d,MsgSource:%s,touser:%s aeskey[%s], imgLocalId[%d], msgLocalId[%d], getBigImgPath()[%s], fullpath[%s], prereq.CRC32[%d] prereq.MsgForwardType[%d], prereq.Source[%d] prereq.NoCommit:[%s]", objArr);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = cqVar;
        lVar.f66575b = new lh6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/uploadmsgimg";
        lVar.f66577d = 625;
        lVar.f66578e = 9;
        lVar.f66579f = 1000000009;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        com.tencent.mm.network.o oVarB = r1Var.dispatcher().B();
        Object[] objArr2 = new Object[1];
        objArr2[0] = oVarB == null ? "acc == null" : Boolean.valueOf(oVarB.isLogin());
        com.tencent.mm.sdk.platformtools.m2.j(str3, "getCdnAuthInfo login:%s", objArr2);
        if (oVarB == null || !oVarB.isLogin()) {
            com.tencent.mm.sdk.platformtools.m2.e(str3, "getCdnAuthInfo accinfo return null. clientimgid:%s", cqVar.f396642d);
        } else {
            if (u2.c(oVarB.p(1), 0, oVarB.n(), oVarB.q(), oVarA.getReqObj(), byteArrayOutputStream, oVarB.isForeground())) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.e(str3, "getCdnAuthInfo failed. clientimgid:%s", cqVar.f396642d);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(27:64|(1:66)|67|(1:72)(1:71)|73|(1:78)(1:77)|79|(1:81)(1:82)|83|(1:85)(1:86)|87|(3:89|(1:91)(1:92)|93)(2:94|(19:96|(1:98)(1:99)|100|(15:102|(1:104)|105|(1:107)|108|(1:110)|111|(1:113)|114|(1:116)|117|(1:119)(1:120)|121|(1:123)|124)(13:125|(1:127)|128|(1:130)|131|(1:133)|134|(1:136)|137|(1:139)|140|(1:142)|143)|144|147|(2:149|(1:151)(10:152|221|155|(4:160|161|219|162)(1:159)|(2:170|(1:173))(0)|(2:175|(1:177)(1:178))(0)|179|(1:181)|182|(2:207|233)(3:(6:217|188|189|223|190|(2:192|(2:194|230)(1:229))(1:198))(1:203)|204|(2:206|232)(1:231))))(1:153)|154|221|155|(5:157|160|161|219|162)(0)|(0)(0)|(0)(0)|179|(0)|182|(1:184)|207|233)(1:145))|146|147|(0)(0)|154|221|155|(0)(0)|(0)(0)|(0)(0)|179|(0)|182|(0)|207|233) */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0639, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x063a, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0573  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0614  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0621 A[Catch: all -> 0x0639, TryCatch #4 {all -> 0x0639, blocks: (B:155:0x061d, B:157:0x0621, B:159:0x0624), top: B:221:0x061d }] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0630  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0645  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x064b  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x064e  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0677  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0683  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x06a3  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x070c  */
    /* JADX WARN: Removed duplicated region for block: B:231:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0179  */
    @Override // dm.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int N5(java.lang.String r42, int r43, dm.f r44, dm.g r45, boolean r46) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1926
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.modelimage.n1.N5(java.lang.String, int, dm.f, dm.g, boolean):int");
    }

    public final String a(String str) {
        r1 r1Var = this.f66997d;
        if (!x8.K0(r1Var.D)) {
            try {
                return str + String.format(" imgsourceurl=\"%s\" ", ((xt.a) ((yt.h2) bv4.n0.c(yt.h2.class))).aa(r1Var.D));
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e(r1Var.f67049d, "checkAddImgSourceUrlToCdnInfo exp:%s", e16);
            }
        }
        return str;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        r1 r1Var = this.f66997d;
        PInt pInt = new PInt();
        dq dqVar = new dq();
        try {
            byte[] bArrC = b3.c(110, bArr, rg0.j1.n().f345592b.f66669d.B().p(1), pInt, dqVar);
            com.tencent.mm.sdk.platformtools.m2.j(r1Var.f67049d, "decodePrepareResponse aeskey[%s], fileid[%s], clientimgid[%s]", dqVar.f397495i, dqVar.f397496m, dqVar.f397490d);
            r1Var.K = dqVar.f397495i;
            ((PluginMessengerFoundation) ((q3) bv4.n0.c(q3.class))).ga(dqVar.f397498o);
            com.tencent.mm.sdk.platformtools.m2.j(r1Var.f67049d, "prepareResponse.ActionFlag:%s", Integer.valueOf(dqVar.f397498o));
            com.tencent.mm.sdk.platformtools.m2.j(r1Var.f67049d, "decodePrepareResponse, clientmediaid:%s, ret:%d", str, Integer.valueOf(pInt.value));
            return bArrC;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e(r1Var.f67049d, "decodePrepareResponse Exception:%s", e16);
            r1Var.K = null;
            return null;
        }
    }
}
