package aw0;

import android.graphics.BitmapFactory;
import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import java.util.Map;
import nt0.s9;
import nt0.u6;
import org.chromium.net.NetError;
import r53.q3;
import wq4.nh5;
import wq4.u26;
import wq4.wh6;
import wq4.xh6;
import yr.y3;

/* loaded from: classes7.dex */
public class o1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0, hb0.i0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f9850d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.o f9851e;

    /* renamed from: f */
    public final String f9852f;

    /* renamed from: g */
    public long f9853g;

    /* renamed from: h */
    public String f9854h;

    /* renamed from: i */
    public final int f9855i;

    /* renamed from: m */
    public final String f9856m;

    /* renamed from: n */
    public final dm.g f9857n;

    /* renamed from: o */
    public final dm.g f9858o;

    /* renamed from: p */
    public final com.tencent.mm.modelimage.d0 f9859p;

    public o1(String str, int i16, dm.g gVar, com.tencent.mm.modelimage.d0 d0Var) {
        this.f9852f = null;
        this.f9855i = 0;
        this.f9857n = null;
        this.f9858o = null;
        this.f9859p = null;
        nh5.a.g(null, str != null);
        nh5.a.g(null, gVar != null);
        nh5.a.g(null, d0Var != null);
        this.f9852f = str;
        this.f9857n = gVar;
        this.f9859p = d0Var;
        this.f9855i = i16;
    }

    public wh6 K(t2 t2Var, com.tencent.mm.modelbase.u0 u0Var) throws Throwable {
        String strL;
        dm.g gVar;
        f2 f2Var;
        Map mapC;
        this.f9850d = u0Var;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new wh6();
        lVar.f66575b = new xh6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/uploadvideo";
        lVar.f66577d = com.tencent.mm.plugin.appbrand.jsapi.pay.u1.CTRL_INDEX;
        lVar.f66578e = 39;
        lVar.f66579f = 1000000039;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f9851e = oVarA;
        wh6 wh6Var = (wh6) oVarA.f66620a.f66594a;
        wh6Var.f413401n = 0;
        dm.g gVar2 = this.f9857n;
        wh6Var.f413400m = (int) gVar2.field_fileLength;
        nh5 nh5Var = new nh5();
        nh5Var.d(new byte[0]);
        wh6Var.f413402o = nh5Var;
        wh6Var.f413397h = 0;
        wh6Var.f413396g = gVar2.field_thumbimgLength;
        nh5 nh5Var2 = new nh5();
        nh5Var2.d(new byte[0]);
        wh6Var.f413398i = nh5Var2;
        wh6Var.f413394e = nt0.w1.s();
        wh6Var.f413395f = gVar2.field_toUser;
        String str = this.f9852f;
        wh6Var.f413393d = str;
        if (t2Var.f9983t == 1) {
            wh6Var.f413410s = 2;
        }
        if (t2Var.f9987x == 3) {
            wh6Var.f413410s = 3;
        }
        wh6Var.f413403p = t2Var.f9976m;
        wh6Var.f413406q = com.tencent.mm.network.v2.a(com.tencent.mm.sdk.platformtools.a3.f181960a) ? 1 : 2;
        wh6Var.f413408r = 2;
        wh6Var.f413421y = gVar2.field_thumbimgLength;
        String str2 = gVar2.field_fileId;
        wh6Var.f413414u = str2;
        wh6Var.f413419x = str2;
        wh6Var.f413418w = 1;
        if (gVar2.b()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideoForCdn", "%s summersafecdn isUploadBySafeCDNWithMD5 field_upload_by_safecdn[%b], field_UploadHitCacheType[%d], crc[%d], aeskey[%s]", N(), Boolean.valueOf(gVar2.field_upload_by_safecdn), Integer.valueOf(gVar2.field_UploadHitCacheType), Integer.valueOf(gVar2.field_filecrc), gVar2.field_aesKey);
            wh6Var.P = 1;
            wh6Var.f413416v = "";
            wh6Var.B = "";
        } else {
            String str3 = gVar2.field_aesKey;
            wh6Var.f413416v = str3;
            wh6Var.B = str3;
        }
        wh6Var.E = gVar2.field_filemd5;
        wh6Var.Q = gVar2.field_mp4identifymd5;
        wh6Var.R = gVar2.field_filecrc;
        t2 t2VarG = b3.g(str);
        if (t2VarG == null || t2VarG.K == 0) {
            strL = L(t2VarG);
        } else {
            String strL2 = L(t2VarG);
            i8 i8Var = new i8();
            i8Var.r3(strL2);
            s9.M(i8Var, s9.D(2), false);
            strL = i8Var.G;
        }
        if (x8.K0(t2VarG.R)) {
            gVar = gVar2;
        } else {
            gVar = gVar2;
            ((xr.y1) ((y3) bv4.n0.c(y3.class))).da(sn0.g0.ch(t2VarG.f9981r, t2VarG.f9977n), t2VarG.R);
            y3 y3Var = (y3) bv4.n0.c(y3.class);
            String weAppSourceUserName = t2VarG.R;
            ((xr.y1) y3Var).getClass();
            kotlin.jvm.internal.o.g(weAppSourceUserName, "weAppSourceUserName");
            if (!x8.K0(weAppSourceUserName)) {
                un4.b bVar = new un4.b();
                if (!x8.K0(strL)) {
                    kotlin.jvm.internal.o.d(strL);
                    bVar.fromXml(strL);
                }
                bVar.L(weAppSourceUserName);
                strL = bVar.toXml();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaInfoMsgSourceService", "tryInsertMsgSource msgSource: " + strL, null);
            } else if (strL == null) {
                strL = "";
            }
        }
        gb0.g1 g1Var = (gb0.g1) ((hb0.o0) bv4.n0.c(hb0.o0.class));
        String str4 = g1Var.f237022d;
        g1Var.f237022d = "";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoInfoFeatureService", "popForwardSnsId:" + str4, null);
        long j16 = t2VarG.K;
        if (j16 != 0 && j16 != -1) {
            i8 i8VarCh = sn0.g0.ch(t2VarG.f9981r, t2VarG.f9977n);
            u6 u6Var = new u6();
            u6Var.f314487b = t2VarG.K;
            u6Var.f314488c = t2VarG.L;
            ((tv.y) ((uv.f0) bv4.n0.c(uv.f0.class))).ma(i8VarCh, u6Var);
            strL = ((tv.y) ((uv.f0) bv4.n0.c(uv.f0.class))).ga(strL, u6Var);
            ((tv.y) ((uv.f0) bv4.n0.c(uv.f0.class))).aa();
        } else if (!str4.isEmpty()) {
            i8 i8VarCh2 = sn0.g0.ch(t2VarG.f9981r, t2VarG.f9977n);
            u6 u6Var2 = new u6();
            u6Var2.f314489d = str4;
            ((tv.y) ((uv.f0) bv4.n0.c(uv.f0.class))).ma(i8VarCh2, u6Var2);
            strL = ((tv.y) ((uv.f0) bv4.n0.c(uv.f0.class))).ga(strL, u6Var2);
            ((tv.y) ((uv.f0) bv4.n0.c(uv.f0.class))).aa();
        }
        wh6Var.f413412t = strL;
        wh6Var.N = t2Var.F;
        String str5 = this.f9856m;
        if (str5 != null) {
            wh6Var.f413404p0 = t2Var.f9965c;
            wh6Var.Z = str5;
        }
        dm.g gVar3 = this.f9858o;
        if (gVar3 != null) {
            if (gVar3.b()) {
                wh6Var.f413407q1 = 1;
                wh6Var.f413399l1 = "";
            } else {
                wh6Var.f413399l1 = gVar3.field_aesKey;
            }
            wh6Var.f413420x0 = gVar3.field_filemd5;
            wh6Var.f413422y0 = gVar3.field_fileId;
            wh6Var.f413405p1 = (int) gVar3.field_fileLength;
        }
        wh6Var.f413415u1 = t2Var.Q;
        t2 t2VarG2 = b3.g(str);
        if (t2VarG2 != null) {
            String strG = t2VarG2.g();
            String str6 = (x8.K0(strG) || (mapC = da.c(strG, "msg", null)) == null) ? null : (String) mapC.get(".msg.videomsg.$originsourcemd5");
            if (x8.K0(str6)) {
                String strF = t2VarG2.f();
                if (w6.k(strF)) {
                    wh6Var.f413409r1 = w6.q(strF);
                }
            } else {
                wh6Var.f413409r1 = str6;
            }
        }
        String strG2 = !x8.K0(t2Var.g()) ? t2Var.g() : !x8.K0(t2Var.N) ? com.tencent.mm.modelimage.a.b(t2Var.N) : "";
        if (!x8.K0(strG2)) {
            if (x8.K0(t2Var.g())) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideoForCdn", "uploadVideo video.recvXml is empty and update: %s", strG2);
                t2Var.f9986w = strG2;
                b3.R(t2Var);
            }
            com.tencent.mm.modelimage.a aVarC = com.tencent.mm.modelimage.a.c(strG2);
            if (aVarC != null && !x8.K0(aVarC.f66809a)) {
                wh6Var.V = aVarC.f66809a;
                wh6Var.Y = aVarC.f66810b;
                wh6Var.X = aVarC.f66812d;
                wh6Var.W = aVarC.f66811c;
            }
        }
        dm.g gVar4 = gVar;
        if (((PluginMessengerFoundation) ((q3) bv4.n0.c(q3.class))).fa(gVar4.field_toUser)) {
            wh6Var.U = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().X(gVar4.field_toUser);
        }
        u26 u26Var = t2Var.E;
        if (u26Var != null && !x8.K0(u26Var.f411249d)) {
            String str7 = u26Var.f411249d;
            if (str7 == null) {
                str7 = "";
            }
            wh6Var.F = str7;
            wh6Var.G = u26Var.f411250e;
            String str8 = u26Var.f411253h;
            if (str8 == null) {
                str8 = "";
            }
            wh6Var.H = str8;
            String str9 = u26Var.f411252g;
            if (str9 == null) {
                str9 = "";
            }
            wh6Var.f413392J = str9;
            String str10 = u26Var.f411251f;
            if (str10 == null) {
                str10 = "";
            }
            wh6Var.I = str10;
            String str11 = u26Var.f411254i;
            if (str11 == null) {
                str11 = "";
            }
            wh6Var.K = str11;
        } else if (u26Var != null && !x8.K0(u26Var.f411252g) && !x8.K0(u26Var.f411251f)) {
            wh6Var.f413392J = u26Var.f411252g;
            wh6Var.I = u26Var.f411251f;
        }
        if (u26Var != null) {
            String str12 = u26Var.f411255m;
            if (str12 == null) {
                str12 = "";
            }
            wh6Var.M = str12;
            String str13 = u26Var.f411256n;
            wh6Var.L = str13 != null ? str13 : "";
        }
        String strLb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).lb(null, str, false);
        BitmapFactory.Options optionsJ0 = com.tencent.mm.sdk.platformtools.x.j0(strLb);
        if (optionsJ0 != null) {
            wh6Var.A = optionsJ0.outWidth;
            wh6Var.f413423z = optionsJ0.outHeight;
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneUploadVideoForCdn", "cdntra getImageOptions for thumb failed path:%s", strLb);
        }
        String strCb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(null, v55.w.f378991s, str, false);
        g2 g2VarAa = g2.aa();
        g2VarAa.getClass();
        int i16 = (x8.K0(strCb) || (f2Var = (f2) g2VarAa.f9761d.get(strCb)) == null) ? 0 : f2Var.f9754h;
        if (i16 == 1) {
            wh6Var.S = 1;
            wh6Var.T = 2;
        } else if (i16 == 2) {
            wh6Var.S = 1;
            wh6Var.T = 1;
        } else if (i16 == 3 || i16 == 6) {
            wh6Var.S = 2;
            wh6Var.T = 3;
        } else if (i16 == 7) {
            wh6Var.S = 3;
            wh6Var.T = 4;
        } else if (i16 != 8) {
            wh6Var.S = 0;
            wh6Var.T = 0;
        } else {
            wh6Var.S = 1;
            wh6Var.T = 5;
        }
        if (t2VarG2 != null && t2VarG2.g() != null) {
            wn4.b bVar2 = new wn4.b();
            bVar2.fromXml(t2VarG2.g(), "msg");
            if (bVar2.k() != null) {
                wh6Var.f413417v1 = bVar2.toXml();
            }
        }
        Object[] objArr = new Object[23];
        objArr[0] = N();
        objArr[1] = str;
        objArr[2] = gVar4.field_toUser;
        String str14 = gVar4.field_aesKey;
        objArr[3] = Integer.valueOf(str14 == null ? -1 : str14.length());
        objArr[4] = gVar4.field_fileId;
        objArr[5] = Integer.valueOf(gVar4.field_thumbimgLength);
        objArr[6] = Integer.valueOf(wh6Var.A);
        objArr[7] = Integer.valueOf(wh6Var.f413423z);
        objArr[8] = x8.G1(wh6Var.B);
        objArr[9] = Integer.valueOf(wh6Var.f413410s);
        objArr[10] = wh6Var.E;
        objArr[11] = Integer.valueOf(wh6Var.P);
        objArr[12] = Integer.valueOf(wh6Var.R);
        objArr[13] = wh6Var.Q;
        objArr[14] = x8.G1(wh6Var.f413416v);
        objArr[15] = wh6Var.F;
        objArr[16] = Integer.valueOf(wh6Var.G);
        objArr[17] = wh6Var.H;
        objArr[18] = wh6Var.K;
        objArr[19] = wh6Var.f413412t;
        objArr[20] = Integer.valueOf(wh6Var.S);
        objArr[21] = Integer.valueOf(wh6Var.T);
        objArr[22] = wh6Var.V;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideoForCdn", "%s summersafecdn cdntra doscene file:%s touser:%s aes:%d fileid:%s thumb:[%d %d %d], thumbaeskey [%s] funcFlag: %d, md5:%s HitMd5:%d CRC32:%d, VideoNewMd5:%s AESKey:%s stream %s streamtime: %d title %s thumburl %s msgSource[%s] msgForwardType[%d] Source[%d], appId[%s]", objArr);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideoForCdn", "Req MsgSource %s", wh6Var.f413412t);
        return wh6Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String L(aw0.t2 r11) throws java.lang.Throwable {
        /*
            r10 = this;
            if (r11 == 0) goto L40
            java.lang.String r0 = r11.M
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r0 != 0) goto Ld
            java.lang.String r11 = r11.M
            goto L41
        Ld:
            long r0 = r11.K
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L24
            java.lang.String r11 = r11.L     // Catch: java.lang.Throwable -> L40
            com.tencent.mm.storage.i8 r11 = sn0.g0.ch(r11, r0)     // Catch: java.lang.Throwable -> L40
            if (r11 == 0) goto L40
            java.lang.String r11 = r11.G     // Catch: java.lang.Throwable -> L40
            java.lang.String r11 = nt0.s9.u(r11)     // Catch: java.lang.Throwable -> L40
            goto L41
        L24:
            java.lang.String r11 = r11.f()
            java.lang.String r11 = com.tencent.mm.vfs.w6.q(r11)
            java.lang.Class<n70.d0> r0 = n70.d0.class
            bv4.m r0 = bv4.n0.c(r0)
            n70.d0 r0 = (n70.d0) r0
            m70.g r0 = (m70.g) r0
            r0.getClass()
            yy0.x0 r0 = yy0.x0.f440511a
            java.lang.String r11 = r0.a(r11)
            goto L41
        L40:
            r11 = 0
        L41:
            int r0 = r10.f9855i
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r11}
            java.lang.String r2 = "MicroMsg.NetSceneUploadVideoForCdn"
            java.lang.String r3 = "createVideoMsgSource preLoadLength: %s, forward uuid %s"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r3, r1)
            if (r0 <= 0) goto L91
            r1 = 1048576(0x100000, float:1.469368E-39)
            if (r0 <= r1) goto L59
            goto L91
        L59:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "<msgsource><videopreloadlen>"
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = "</videopreloadlen>"
            r1.append(r0)
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r11)
            if (r0 != 0) goto L7b
            java.lang.String r0 = "<sec_msg_node><uuid>"
            r1.append(r0)
            r1.append(r11)
            java.lang.String r11 = "</uuid></sec_msg_node>"
            r1.append(r11)
        L7b:
            java.lang.String r11 = "</msgsource>"
            r1.append(r11)
            com.tencent.mm.plugin.report.service.g0 r2 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            r3 = 354(0x162, double:1.75E-321)
            r5 = 35
            r7 = 1
            r9 = 0
            r2.idkeyStat(r3, r5, r7, r9)
            java.lang.String r11 = r1.toString()
            return r11
        L91:
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r11)
            if (r0 == 0) goto L9c
            java.lang.String r11 = nt0.s9.n()
            return r11
        L9c:
            java.lang.String r11 = nt0.s9.o(r11)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: aw0.o1.L(aw0.t2):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:228:0x044d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void M(int r47, int r48, int r49, java.lang.String r50, wq4.xh6 r51, com.tencent.mm.modelbase.n1 r52) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1763
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: aw0.o1.M(int, int, int, java.lang.String, wq4.xh6, com.tencent.mm.modelbase.n1):void");
    }

    public final String N() {
        return this.f9852f + "_" + hashCode();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) throws Throwable {
        String str = this.f9852f;
        t2 t2VarG = b3.g(str);
        if (t2VarG != null) {
            this.f9853g = t2VarG.f9977n;
            this.f9854h = t2VarG.f9981r;
            K(t2VarG, u0Var);
            return dispatch(sVar, this.f9851e, this);
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneUploadVideoForCdn", "Get info Failed file:" + str, null);
        this.f9859p.a(3, -1);
        return -1;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getDispatchInterceptRet(com.tencent.mm.network.s sVar, com.tencent.mm.network.v0 v0Var, com.tencent.mm.network.l0 l0Var) {
        return dv0.d1.a(new g73.a(this.f9853g, this.f9854h), this) ? NetError.ERR_SSL_BAD_RECORD_MAC_ALERT : super.getDispatchInterceptRet(sVar, v0Var, l0Var);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return com.tencent.mm.plugin.appbrand.jsapi.pay.u1.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) throws Throwable {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideoForCdn", "%s cdntra onGYNetEnd errtype[%d %d]", N(), Integer.valueOf(i17), Integer.valueOf(i18));
        M(i16, i17, i18, str, (xh6) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a, this);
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
        b3.H(this.f9852f);
    }

    public o1(String str, String str2, int i16, dm.g gVar, com.tencent.mm.modelimage.d0 d0Var) {
        this.f9852f = null;
        this.f9855i = 0;
        this.f9857n = null;
        this.f9858o = null;
        this.f9859p = null;
        nh5.a.g(null, str != null);
        nh5.a.g(null, gVar != null);
        nh5.a.g(null, d0Var != null);
        this.f9852f = str;
        this.f9857n = gVar;
        this.f9859p = d0Var;
        this.f9855i = i16;
        this.f9856m = str2;
    }

    public o1(String str, String str2, int i16, dm.g gVar, dm.g gVar2, com.tencent.mm.modelimage.d0 d0Var) {
        this.f9852f = null;
        this.f9855i = 0;
        this.f9857n = null;
        this.f9858o = null;
        this.f9859p = null;
        nh5.a.g(null, str != null);
        nh5.a.g(null, gVar != null);
        nh5.a.g(null, d0Var != null);
        this.f9852f = str;
        this.f9857n = gVar;
        this.f9859p = d0Var;
        this.f9855i = i16;
        this.f9858o = gVar2;
        this.f9856m = str2;
    }
}
