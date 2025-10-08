package aw0;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import wq4.on5;

/* loaded from: classes7.dex */
public class s1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f9919d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.o f9920e;

    /* renamed from: f */
    public final String f9921f;

    /* renamed from: g */
    public final int f9922g;

    /* renamed from: h */
    public String f9923h;

    /* renamed from: i */
    public dm.g f9924i;

    /* renamed from: m */
    public final com.tencent.mm.modelimage.d0 f9925m;

    /* renamed from: n */
    public t2 f9926n;

    /* renamed from: o */
    public String f9927o;

    /* renamed from: p */
    public t2 f9928p;

    /* renamed from: q */
    public dm.g f9929q;

    /* renamed from: r */
    public ro4.e f9930r;

    /* renamed from: s */
    public final ap4.f f9931s = new u1(this);

    public s1(String str, int i16, dm.g gVar, com.tencent.mm.modelimage.d0 d0Var) {
        this.f9921f = null;
        this.f9922g = 0;
        this.f9924i = null;
        this.f9925m = null;
        nh5.a.g(null, str != null);
        nh5.a.g(null, d0Var != null);
        this.f9921f = str;
        this.f9924i = gVar;
        this.f9925m = d0Var;
        this.f9922g = i16;
    }

    public static int K(s1 s1Var) {
        int i16;
        s1Var.getClass();
        int i17 = 0;
        String strCb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(null, v55.w.f378991s, s1Var.f9926n.d(), false);
        if (ez0.c.a(strCb)) {
            ez0.b bVar = new ez0.b();
            long jA = bVar.a(strCb);
            long j16 = bVar.f224633a;
            if (jA < 131072 && jA > 0 && (i16 = s1Var.f9926n.f9976m) > 5) {
                long j17 = bVar.f224634b;
                if (j17 > 0 && j16 > 0 && (i17 = ((int) j16) + ((int) ((j17 * 5) / i16))) <= 131072) {
                    i17 += 131072;
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideoOriginCgi", "%s check preload length[%d] moovPos[%d %d] duration[%d] filelen[%d]", s1Var.N(), Integer.valueOf(i17), Long.valueOf(jA), Long.valueOf(j16), Integer.valueOf(s1Var.f9926n.f9976m), Long.valueOf(bVar.f224634b));
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneUploadVideoOriginCgi", "%s check preload length but it not mp4.", s1Var.N());
        }
        return i17;
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0146 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0141 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:168:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String L(java.lang.String r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 330
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: aw0.s1.L(java.lang.String):java.lang.String");
    }

    public final void M(t2 t2Var, dm.g gVar, dm.g gVar2) throws Throwable {
        lx.b bVarMa;
        t2 t2VarG;
        t2Var.f9974k = x8.i1();
        t2Var.p(199);
        t2Var.U = 2098436;
        b3.R(t2Var);
        String str = t2Var.S;
        if (b3.s() && gVar2 != null && !x8.K0(str) && (t2VarG = b3.g(str)) != null) {
            t2VarG.f9974k = x8.i1();
            t2VarG.p(199);
            t2VarG.U = z41.y.CTRL_INDEX;
            b3.R(t2VarG);
        }
        i8 i8VarCh = sn0.g0.ch(this.f9926n.h(), this.f9926n.f9977n);
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).ya(iw1.d0.clicfg_c2c_video_retransmit_use_link_enable, v55.y.RepairerConfig_Media_C2CVideoReTransmitUseLink_Int, 0) == 1) {
            String str2 = this.f9921f;
            if (i8VarCh != null && gVar != null) {
                String strCb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(i8VarCh, v55.w.f378991s, str2, false);
                String strLb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).lb(i8VarCh, str2, false);
                if (w6.k(strCb)) {
                    if (x8.K0(t2Var.f())) {
                        String strQ = w6.q(strLb);
                        bVarMa = ((at1.a) ((mx.e) bv4.n0.c(mx.e.class))).Ia(strCb, i8VarCh.getType(), gVar.field_filemd5, null);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideoOriginCgi", "check video thumb dup, fileName = " + str2 + " result = " + ((at1.a) ((mx.e) bv4.n0.c(mx.e.class))).Ia(strLb, i8VarCh.getType(), strQ, null).f301238a, null);
                    } else {
                        bVarMa = ((at1.a) ((mx.e) bv4.n0.c(mx.e.class))).Ma(this.f9926n.f(), strCb, strLb, i8VarCh.getType(), this.f9926n.f9976m, w6.q(this.f9926n.f()));
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideoOriginCgi", "check video dup, fileName = " + str2 + " result = " + bVarMa.f301238a, null);
                }
            }
            if (gVar2 == null || x8.K0(str) || i8VarCh == null) {
                return;
            }
            String strDa = ((gb0.c) ((dp4.m) bv4.n0.c(dp4.m.class))).da(i8VarCh, false);
            if (w6.k(strDa)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideoOriginCgi", "check video dup origin, fileName = " + str2 + " result = " + ((at1.a) ((mx.e) bv4.n0.c(mx.e.class))).Ia(strDa, i8VarCh.getType(), gVar2.field_filemd5, null).f301238a, null);
            }
        }
    }

    public final String N() {
        return this.f9921f + "_" + hashCode();
    }

    public final void O(int i16, int i17, String str, on5 on5Var, com.tencent.mm.modelbase.n1 n1Var) throws Throwable {
        int i18;
        this.f9926n.f9974k = x8.i1();
        if (on5Var != null) {
            this.f9926n.f9965c = on5Var.f406689d;
            this.f9923h = on5Var.f406690e;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideoOriginCgi", "%s dkmsgid  set svrmsgid %d -> %d", N(), Long.valueOf(this.f9926n.f9965c), Integer.valueOf(yy0.o1.f440468r));
        if (10007 == yy0.o1.f440467q && (i18 = yy0.o1.f440468r) != 0) {
            t2 t2Var = this.f9926n;
            if (t2Var.f9965c != 0) {
                t2Var.f9965c = i18;
                yy0.o1.f440468r = 0;
            }
        }
        t2 t2Var2 = this.f9926n;
        t2Var2.U = 1028;
        b3.R(t2Var2);
        String str2 = this.f9921f;
        if (on5Var != null) {
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(this.f9926n.h(), true);
            boolean zO2 = (d3VarN == null || ((int) d3VarN.f61774x2) <= 0) ? false : d3VarN.o2();
            com.tencent.mm.modelimage.d0 d0Var = this.f9925m;
            if (zO2 || com.tencent.mm.storage.d3.q4(this.f9926n.h())) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideoOriginCgi", "%s upload to biz :%s", N(), this.f9926n.h());
                if (this.f9926n.f9965c < 0) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneUploadVideoOriginCgi", "ERR: finish video invaild MSGSVRID :" + this.f9926n.f9965c + " file:" + str2 + " toUser:" + this.f9926n.h(), null);
                    b3.H(str2);
                    d0Var.a(3, -1);
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideoOriginCgi", "%s not upload to biz", N());
                if (this.f9926n.f9965c <= 0) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneUploadVideoOriginCgi", "ERR: finish video invaild MSGSVRID :" + this.f9926n.f9965c + " file:" + str2 + " toUser:" + this.f9926n.h(), null);
                    b3.H(str2);
                    d0Var.a(3, -1);
                }
            }
        }
        String strCb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(null, v55.w.f378991s, str2, false);
        String strL = L(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).lb(null, str2, false));
        ap4.g gVar = new ap4.g();
        t2 t2Var3 = this.f9926n;
        gVar.f8644j = t2Var3.f9977n;
        gVar.f8649o = t2Var3.h();
        gVar.f8637c = this.f9931s;
        gVar.f8636b = 2;
        gVar.f8635a = 4;
        gVar.f8638d = strCb;
        gVar.f8639e = strL;
        ((qo4.r) ((ro4.f) bv4.n0.c(ro4.f.class))).getClass();
        ap4.e eVar = new ap4.e();
        this.f9930r = eVar;
        eVar.d(gVar);
        fs4.d0.f233201a.h(str2);
        this.f9919d.onSceneEnd(i16, i17, str, n1Var);
    }

    @Override // com.tencent.mm.modelbase.n1
    public void cancel() {
        ro4.e eVar = this.f9930r;
        if (eVar != null) {
            ((ap4.e) eVar).f();
        }
        super.cancel();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x00fb  */
    @Override // com.tencent.mm.modelbase.n1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int doScene(com.tencent.mm.network.s r21, com.tencent.mm.modelbase.u0 r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 562
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: aw0.s1.doScene(com.tencent.mm.network.s, com.tencent.mm.modelbase.u0):int");
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 6828;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) throws Throwable {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideoOriginCgi", "%s cdntra onGYNetEnd errtype[%d %d]", N(), Integer.valueOf(i17), Integer.valueOf(i18));
        on5 on5Var = (on5) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        String str2 = this.f9921f;
        t2 t2VarG = b3.g(str2);
        this.f9926n = t2VarG;
        com.tencent.mm.modelimage.d0 d0Var = this.f9925m;
        if (t2VarG == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneUploadVideoOriginCgi", "ERR: onGYNetEnd Get INFO FAILED :" + str2, null);
            this.f9919d.onSceneEnd(i17, i18, str, this);
            d0Var.a(3, -1);
            return;
        }
        if (i17 == 4 && i18 == 102) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneUploadVideoOriginCgi", "summersafecdn ERR: MM_ERR_GET_AESKEY_FAILED errtype:" + i17 + " errCode:" + i18 + "  file:" + str2 + " user:" + this.f9926n.h(), null);
            this.f9919d.onSceneEnd(i17, i18, str, this);
            d0Var.a(i17, i18);
            return;
        }
        if (i17 == 4 && i18 == -22) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneUploadVideoOriginCgi", "ERR: onGYNetEnd BLACK  errtype:" + i17 + " errCode:" + i18 + "  file:" + str2 + " user:" + this.f9926n.h(), null);
            b3.E(str2);
            this.f9919d.onSceneEnd(i17, i18, str, this);
            d0Var.a(i17, i18);
            return;
        }
        if (i17 == 4 && i18 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneUploadVideoOriginCgi", "ERR: onGYNetEnd SERVER FAILED errtype:" + i17 + " errCode:" + i18 + "  file:" + str2 + " user:" + this.f9926n.h(), null);
            b3.H(str2);
            this.f9919d.onSceneEnd(i17, i18, str, this);
            d0Var.a(i17, i18);
            return;
        }
        if (i17 == 0 && i18 == 0) {
            O(i17, i18, str, on5Var, this);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneUploadVideoOriginCgi", "ERR: onGYNetEnd FAILED (WILL RETRY) errtype:" + i17 + " errCode:" + i18 + "  file:" + str2 + " user:" + this.f9926n.h(), null);
        b3.H(str2);
        this.f9919d.onSceneEnd(i17, i18, str, this);
        d0Var.a(i17, i18);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return 1;
    }

    @Override // com.tencent.mm.modelbase.n1
    public com.tencent.mm.modelbase.p1 securityVerificationChecked(com.tencent.mm.network.v0 v0Var) {
        return com.tencent.mm.modelbase.p1.EOk;
    }

    @Override // com.tencent.mm.modelbase.n1
    public void setSecurityCheckError(com.tencent.mm.modelbase.o1 o1Var) {
        b3.H(this.f9921f);
    }
}
