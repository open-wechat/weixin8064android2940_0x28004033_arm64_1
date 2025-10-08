package x30;

import ah0.v;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import d30.o0;
import dv0.d1;
import kotlin.coroutines.Continuation;
import org.chromium.net.NetError;
import sn0.g0;
import wq4.ep3;
import wq4.gp3;
import wq4.hp3;
import wq4.kh6;
import wq4.lh6;
import wq4.nh5;
import wq4.oh5;

/* loaded from: classes7.dex */
public final class r extends ug0.g {

    /* renamed from: f */
    public static final g f419768f = new g(null);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(ug0.o service) {
        super(service);
        kotlin.jvm.internal.o.g(service, "service");
    }

    public static final k30.h I3(r rVar, k30.g gVar, long j16, long j17, String str) {
        rVar.getClass();
        gVar.getClass();
        i8 i8VarK = g0.U0.k(str, j16);
        if (i8VarK == null) {
            k30.h hVar = new k30.h(k30.i.f285967e, gVar);
            hVar.f285964c = j16;
            hVar.f285965d = j17;
            return hVar;
        }
        if (i8VarK.P0() == 0 || i8VarK.S0() != 2) {
            return null;
        }
        k30.h hVar2 = new k30.h(k30.i.f285974o, gVar);
        hVar2.f285964c = j16;
        hVar2.f285965d = j17;
        return hVar2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:140:0x00cb, code lost:
    
        if (r12 != null) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x00eb, code lost:
    
        if (r12 != null) goto L150;
     */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x025b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object J3(x30.r r9, k30.g r10, k30.e r11, kotlin.coroutines.Continuation r12) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 714
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x30.r.J3(x30.r, k30.g, k30.e, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void K3(k30.c event) {
        kotlin.jvm.internal.o.g(event, "event");
        ((o30.r) n0.c(o30.r.class)).Pa().put(event.f285928a.f285956d + '_' + event.f285930c, Float.valueOf(event.f285932e));
        v.V(new h(event));
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object L3(k30.g r10, k30.e r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x30.r.L3(k30.g, k30.e, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void M3(k30.g gVar, String str) {
        lx.b bVarIa = ((at1.a) ((mx.e) n0.c(mx.e.class))).Ia(str, 3, null, null);
        m2.j("MicroMsg.ImgUpload.MsgImgSyncSendFSC", "imageCheckDup[" + gVar.f285958f + "] %s ret:%s hitCache:%s copyResult:%s replaceResult:%s", str, Integer.valueOf(bVarIa.f301238a), Boolean.valueOf(bVarIa.f301239b), Boolean.valueOf(bVarIa.f301240c), Long.valueOf(bVarIa.f301241d));
    }

    public final Object N3(l30.d dVar, l30.g gVar, k30.e eVar, Continuation continuation) {
        String appId;
        String strK;
        String strM;
        String strO;
        String xml;
        on4.d dVar2 = dVar.f295468c;
        kh6 kh6Var = new kh6();
        oh5 oh5Var = new oh5();
        oh5Var.f406577d = gVar.f295490e;
        oh5Var.f406578e = true;
        kh6Var.f403133d = oh5Var;
        oh5 oh5Var2 = new oh5();
        oh5Var2.f406577d = gVar.f295488c;
        oh5Var2.f406578e = true;
        kh6Var.f403134e = oh5Var2;
        oh5 oh5Var3 = new oh5();
        oh5Var3.f406577d = gVar.f295489d;
        oh5Var3.f406578e = true;
        kh6Var.f403135f = oh5Var3;
        kh6Var.f403141n = 3;
        o0 o0Var = gVar.f295492g;
        kh6Var.f403142o = o0Var.f207684f;
        kh6Var.H = o0Var.f207692n;
        kh6Var.C = dVar2.o().u();
        kh6Var.B = dVar2.o().r();
        kh6Var.f403162z = dVar2.o().t();
        kh6Var.A = (int) dVar2.o().s();
        kh6Var.f403136g = (int) dVar2.o().s();
        kh6Var.f403137h = 0;
        kh6Var.f403138i = (int) dVar2.o().s();
        nh5 nh5Var = new nh5();
        nh5Var.d(new byte[0]);
        kh6Var.f403140m = nh5Var;
        on4.b bVarK = dVar2.k();
        if (bVarK == null || (appId = bVarK.getAppId()) == null) {
            appId = "";
        }
        kh6Var.f403132J = appId;
        on4.b bVarK2 = dVar2.k();
        if (bVarK2 == null || (strK = bVarK2.k()) == null) {
            strK = "";
        }
        kh6Var.M = strK;
        on4.b bVarK3 = dVar2.k();
        if (bVarK3 == null || (strM = bVarK3.m()) == null) {
            strM = "";
        }
        kh6Var.K = strM;
        on4.b bVarK4 = dVar2.k();
        if (bVarK4 == null || (strO = bVarK4.o()) == null) {
            strO = "";
        }
        kh6Var.L = strO;
        kh6Var.f403157w = 1;
        kh6Var.Q = "";
        String strZ = dVar2.o().z();
        if (strZ == null) {
            strZ = "";
        }
        kh6Var.T = strZ;
        un4.v vVarU = dVar2.u();
        if (vVarU != null) {
            hp3 hp3Var = new hp3();
            hp3Var.f400946d = vVarU.getAppId();
            hp3Var.f400949g = vVarU.k();
            hp3Var.f400948f = vVarU.getIconUrl();
            hp3Var.f400947e = vVarU.getNickname();
            hp3Var.f400951i = String.valueOf(vVarU.o());
            hp3Var.f400950h = vVarU.m();
            hp3Var.f400952m = vVarU.p();
            kh6Var.Y = hp3Var;
        }
        un4.j jVarR = dVar2.r();
        if (jVarR != null) {
            gp3 gp3Var = new gp3();
            gp3Var.f400134d = jVarR.m();
            gp3Var.f400135e = jVarR.k();
            kh6Var.X = gp3Var;
        }
        un4.e eVarM = dVar2.m();
        if (eVarM != null) {
            ep3 ep3Var = new ep3();
            ep3Var.f398359e = eVarM.k();
            ep3Var.f398358d = eVarM.p();
            Long lR = eVarM.r();
            ep3Var.f398360f = lR != null ? (int) lR.longValue() : -1;
            Long lM = eVarM.m();
            ep3Var.f398361g = lM != null ? lM.longValue() : -1L;
            Long lS = eVarM.s();
            ep3Var.f398362h = lS != null ? (int) lS.longValue() : -1;
            Long lO = eVarM.o();
            ep3Var.f398363i = lO != null ? (int) lO.longValue() : -1;
            kh6Var.f403153t1 = ep3Var;
        }
        if (dVar.f295470e == 1) {
            kh6Var.I = 1;
            kh6Var.f403156v = "";
            kh6Var.D = "";
        } else {
            kh6Var.f403156v = dVar2.o().k();
            kh6Var.D = dVar2.o().p();
        }
        int i16 = gVar.f295491f;
        kh6Var.f403143p = i16;
        if (i16 == 1) {
            kh6Var.f403158x = (int) dVar2.o().w();
            kh6Var.f403160y = (int) dVar2.o().getLength();
            kh6Var.f403152t = dVar2.o().m();
            kh6Var.f403154u = dVar2.o().o();
        } else {
            kh6Var.f403158x = 0;
            kh6Var.f403160y = (int) dVar2.o().getLength();
            kh6Var.f403152t = "";
            kh6Var.f403154u = dVar2.o().o();
        }
        kh6Var.G = dVar.f295471f;
        kh6Var.F = dVar2.o().getMd5();
        kh6Var.U = (int) dVar2.o().x();
        kh6Var.W = dVar2.o().A();
        kh6Var.Z = dVar2.o().B();
        wn4.b bVar = o0Var.f207697s;
        if (bVar == null || (xml = bVar.toXml()) == null) {
            xml = "";
        }
        kh6Var.f403151s1 = xml;
        on4.c cVarY = dVar2.o().y();
        if (cVarY != null) {
            kh6Var.f403144p0 = cVarY.k();
            kh6Var.f403159x0 = (int) cVarY.s();
            kh6Var.f403161y0 = cVarY.getMd5();
            kh6Var.f403139l1 = cVarY.m();
            kh6Var.f403145p1 = (int) cVarY.r();
            kh6Var.f403147q1 = cVarY.p();
            kh6Var.f403149r1 = cVarY.o();
            kh6Var.f403155u1 = (int) cVarY.t();
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 110;
        lVar.f66576c = "/cgi-bin/micromsg-bin/uploadmsgimg";
        lVar.f66574a = kh6Var;
        lVar.f66575b = new lh6();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        com.tencent.mm.modelbase.i iVar = new com.tencent.mm.modelbase.i();
        iVar.k(oVarA);
        g73.a aVar = new g73.a(eVar.f285941a, eVar.f285942b);
        com.tencent.mm.modelbase.g gVar2 = iVar.f66555d;
        kotlin.jvm.internal.o.f(gVar2, "scene(...)");
        if (!d1.a(aVar, gVar2)) {
            Object objB = ch0.h.b(iVar, continuation);
            return objB == uh5.a.f373049d ? objB : (com.tencent.mm.modelbase.f) objB;
        }
        com.tencent.mm.modelbase.f fVar = new com.tencent.mm.modelbase.f();
        fVar.f66520a = 3;
        fVar.f66521b = NetError.ERR_SSL_BAD_RECORD_MAC_ALERT;
        fVar.f66522c = "";
        fVar.f66523d = null;
        fVar.f66525f = iVar;
        fVar.f66524e = gVar2;
        return fVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object O3(k30.g r24, kotlin.coroutines.Continuation r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 496
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x30.r.O3(k30.g, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object P3(k30.g r10, kotlin.coroutines.Continuation r11) throws java.lang.Throwable {
        /*
            r9 = this;
            boolean r0 = r11 instanceof x30.o
            if (r0 == 0) goto L13
            r0 = r11
            x30.o r0 = (x30.o) r0
            int r1 = r0.f419748i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f419748i = r1
            goto L18
        L13:
            x30.o r0 = new x30.o
            r0.<init>(r9, r11)
        L18:
            java.lang.Object r11 = r0.f419746g
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f419748i
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L47
            if (r2 == r4) goto L33
            if (r2 != r3) goto L2b
            kotlin.ResultKt.throwOnFailure(r11)
            goto L9b
        L2b:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L33:
            java.lang.Object r10 = r0.f419745f
            i30.a r10 = (i30.a) r10
            java.lang.Object r2 = r0.f419744e
            k30.g r2 = (k30.g) r2
            java.lang.Object r4 = r0.f419743d
            x30.r r4 = (x30.r) r4
            kotlin.ResultKt.throwOnFailure(r11)
            r8 = r11
            r11 = r10
            r10 = r2
            r2 = r8
            goto L80
        L47:
            kotlin.ResultKt.throwOnFailure(r11)
            k30.c r11 = new k30.c
            k30.d r2 = k30.d.f285937d
            r11.<init>(r10, r2)
            r9.K3(r11)
            i30.a r11 = new i30.a
            int r2 = r10.f285954b
            java.lang.String r5 = r10.f285956d
            d30.o0 r6 = r10.f285957e
            java.lang.String r7 = r10.f285953a
            r11.<init>(r7, r2, r5, r6)
            java.lang.String r2 = "<set-?>"
            java.lang.String r5 = r10.f285958f
            kotlin.jvm.internal.o.g(r5, r2)
            r11.f266527e = r5
            v30.b r2 = v30.e.f377995f
            v30.e r2 = r2.a()
            r0.f419743d = r9
            r0.f419744e = r10
            r0.f419745f = r11
            r0.f419748i = r4
            java.lang.Object r2 = r2.I3(r11, r0)
            if (r2 != r1) goto L7f
            return r1
        L7f:
            r4 = r9
        L80:
            i30.b r2 = (i30.b) r2
            java.util.Map r5 = r10.f285960h
            java.util.Map r11 = r11.f266528f
            java.util.HashMap r5 = (java.util.HashMap) r5
            r5.putAll(r11)
            r11 = 0
            r0.f419743d = r11
            r0.f419744e = r11
            r0.f419745f = r11
            r0.f419748i = r3
            java.lang.Object r11 = r4.Q3(r10, r2, r0)
            if (r11 != r1) goto L9b
            return r1
        L9b:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: x30.r.P3(k30.g, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x019f A[PHI: r2 r4 r5 r8 r12
  0x019f: PHI (r2v6 java.lang.String) = (r2v0 java.lang.String), (r2v16 java.lang.String) binds: [B:156:0x019a, B:154:0x0197] A[DONT_GENERATE, DONT_INLINE]
  0x019f: PHI (r4v8 i30.b) = (r4v1 i30.b), (r4v11 i30.b) binds: [B:156:0x019a, B:154:0x0197] A[DONT_GENERATE, DONT_INLINE]
  0x019f: PHI (r5v5 k30.g) = (r5v1 k30.g), (r5v7 k30.g) binds: [B:156:0x019a, B:154:0x0197] A[DONT_GENERATE, DONT_INLINE]
  0x019f: PHI (r8v4 x30.r) = (r8v1 x30.r), (r8v6 x30.r) binds: [B:156:0x019a, B:154:0x0197] A[DONT_GENERATE, DONT_INLINE]
  0x019f: PHI (r12v4 k30.c) = (r12v1 k30.c), (r12v6 k30.c) binds: [B:156:0x019a, B:154:0x0197] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0307  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object Q3(k30.g r22, i30.b r23, kotlin.coroutines.Continuation r24) {
        /*
            Method dump skipped, instructions count: 794
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x30.r.Q3(k30.g, i30.b, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
