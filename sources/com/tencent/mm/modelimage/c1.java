package com.tencent.mm.modelimage;

import com.tencent.mm.R;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import hu0.c3;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import r53.i3;
import wq4.oh5;
import wq4.u93;
import wq4.v93;

/* loaded from: classes7.dex */
public class c1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0, d30.g0 {
    public static final boolean D;
    public String A;
    public int B;
    public final hu0.m0 C;

    /* renamed from: d */
    public final String f66825d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.v0 f66826e;

    /* renamed from: f */
    public com.tencent.mm.modelbase.u0 f66827f;

    /* renamed from: g */
    public final com.tencent.mm.modelbase.o f66828g;

    /* renamed from: h */
    public final long f66829h;

    /* renamed from: i */
    public final long f66830i;

    /* renamed from: m */
    public final long f66831m;

    /* renamed from: n */
    public int f66832n;

    /* renamed from: o */
    public final int f66833o;

    /* renamed from: p */
    public final com.tencent.mm.modelstat.t f66834p;

    /* renamed from: q */
    public final long f66835q;

    /* renamed from: r */
    public final i8 f66836r;

    /* renamed from: s */
    public String f66837s;

    /* renamed from: t */
    public long f66838t;

    /* renamed from: u */
    public int f66839u;

    /* renamed from: v */
    public boolean f66840v;

    /* renamed from: w */
    public String f66841w;

    /* renamed from: x */
    public String f66842x;

    /* renamed from: y */
    public int f66843y;

    /* renamed from: z */
    public boolean f66844z;

    static {
        boolean z16 = false;
        if ("1".equals(qy1.d.g().j("clicfg_c2c_wxam_recv", "0", false, true)) || vs4.c.a()) {
            z16 = true;
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        if (z16) {
            r4.G().putBoolean("recvC2CImageUseWxam", true);
        }
        com.tencent.mm.sdk.platformtools.m2.j("NetSceneGetMsgImg", "recvC2CImageUseWxam, use = " + z16, null);
        D = z16;
    }

    public c1(long j16, long j17, String str, int i16, com.tencent.mm.modelbase.v0 v0Var) {
        this(j16, j17, str, i16, v0Var, -1);
    }

    public final boolean K(e0 e0Var, String str, long j16) {
        String str2;
        String str3;
        py2.c cVar;
        if (x8.K0(e0Var.f66897v)) {
            return false;
        }
        Map mapC = da.c(e0Var.f66897v, "msg", null);
        if (mapC == null) {
            com.tencent.mm.sdk.platformtools.m2.e(this.f66825d, "parse cdnInfo failed. [%s]", e0Var.f66897v);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f66825d, "img cdn info %s", e0Var.f66897v);
        on4.d dVar = new on4.d();
        dVar.fromXml(e0Var.f66897v);
        this.f66843y = 0;
        if (this.f66833o != 1) {
            str2 = (String) mapC.get(".msg.img.$cdnmidimgurl");
            this.f66843y = x8.O((String) mapC.get(".msg.img.$length"), 0);
        } else {
            str2 = (String) mapC.get(".msg.img.$cdnbigimgurl");
            this.f66843y = x8.O((String) mapC.get(".msg.img.$hdlength"), 0);
        }
        String str4 = str2;
        if (this.f66833o != 1) {
            str3 = (String) mapC.get(".msg.img.$tpurl");
            if (!x8.K0(str3)) {
                this.f66843y = x8.O((String) mapC.get(".msg.img.$tplength"), 0);
            }
        } else {
            str3 = (String) mapC.get(".msg.img.$tphdurl");
            if (!x8.K0(str3)) {
                this.f66843y = x8.O((String) mapC.get(".msg.img.$tphdlength"), 0);
            }
        }
        int iO = x8.O((String) mapC.get(".msg.img.$hevc_mid_size"), 0);
        if (this.f66843y <= 1 && iO >= 0) {
            this.f66843y = iO;
        }
        HashMap map = new HashMap();
        map.put("msgid", String.valueOf(this.f66836r.P0()));
        if (x8.K0(dVar.o().m()) && x8.K0(dVar.o().E())) {
            map.put("source_format", String.valueOf(2));
        } else {
            map.put("source_format", String.valueOf(1));
            if (dVar.o().w() == 0) {
                map.put("source_filesize", String.valueOf(dVar.o().w()));
            } else {
                map.put("source_filesize", String.valueOf(dVar.o().D()));
            }
        }
        if (x8.K0(str4) && x8.K0(str3)) {
            com.tencent.mm.sdk.platformtools.m2.e(this.f66825d, "cdntra get cdnUrlfailed.", null);
            return false;
        }
        String str5 = (String) mapC.get(".msg.img.$aeskey");
        if (x8.K0(str5)) {
            com.tencent.mm.sdk.platformtools.m2.e(this.f66825d, "cdntra get aes key failed.", null);
            return false;
        }
        this.f66837s = hu0.x1.b("downimg", e0Var.f66890o, this.f66836r.V0(), "" + this.f66836r.getMsgId());
        boolean z16 = this.f66840v && ((nt1.z) ((qt1.u) bv4.n0.c(qt1.u.class))).ma();
        if (z16) {
            this.f66837s += "_hevc";
        }
        if (x8.K0(this.f66837s)) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f66825d, "cdntra genClientId failed not use cdn imgLocalId:%d", Long.valueOf(this.f66831m));
            return false;
        }
        String str6 = (String) mapC.get(".msg.img.$md5");
        if (x8.K0(str3) && !x8.K0(str6) && (x8.K0((String) mapC.get(".msg.img.$cdnbigimgurl")) || this.f66833o == 1)) {
            synchronized (py2.c.class) {
                if (py2.c.f331858a == null) {
                    py2.c.f331858a = new py2.c();
                }
                cVar = py2.c.f331858a;
            }
            cVar.getClass();
            rg0.j1.b().c();
            String strG = ((k43.n) ((m43.e) bv4.n0.c(m43.e.class))).aa().g(str6, this.f66843y);
            int iL = (int) w6.l(strG);
            int i16 = this.f66843y;
            int i17 = i16 - iL;
            String str7 = this.f66825d;
            Object[] objArr = new Object[8];
            objArr[0] = Integer.valueOf(i16);
            objArr[1] = str6;
            objArr[2] = mapC.get(".msg.img.$cdnbigimgurl");
            objArr[3] = Boolean.valueOf(this.f66833o == 1);
            objArr[4] = Integer.valueOf(iL);
            objArr[5] = strG;
            objArr[6] = Integer.valueOf(i17);
            objArr[7] = this.f66842x;
            com.tencent.mm.sdk.platformtools.m2.j(str7, "MediaCheckDuplicationStorage: totallen:%s md5:%s big:%s NOcompress:%s  dup(len:%d path:%s) diffLen:%d to:%s", objArr);
            if (!x8.K0(strG) && i17 >= 0 && i17 <= 16) {
                com.tencent.mm.sdk.platformtools.m2.j(this.f66825d, "MediaCheckDuplicationStorage copy dup file now :%s -> %s [%b]", strG, this.f66842x, Boolean.valueOf(!x8.D0(strG, this.f66842x) && w6.d(strG, this.f66842x, false) >= 0));
                int i18 = this.f66843y;
                L(e0Var, i18, i18, 0, null);
                if (this.f66836r != null) {
                    ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().e0(new s53.d0(this.f66836r.V0(), "update", this.f66836r, 0));
                }
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13267, str4, Long.valueOf(this.f66836r.P0()), str6, Long.valueOf(this.f66836r.getCreateTime() / 1000), this.f66836r.V0(), 3, Integer.valueOf(iL));
                return true;
            }
        }
        this.A = str6;
        com.tencent.mm.sdk.platformtools.m2.j(this.f66825d, "checkUseCdn: %s, %s", Boolean.valueOf(this.f66840v), Boolean.valueOf(z16));
        dm.l lVar = new dm.l();
        if (z16) {
            lVar.f214947d = "task_NetSceneGetMsgImg_1";
            lVar.field_mediaId = this.f66837s;
            lVar.field_supportFormats = new int[]{1, 2};
        } else {
            lVar.f214947d = "task_NetSceneGetMsgImg_2";
            lVar.field_mediaId = this.f66837s;
            lVar.field_supportFormats = new int[]{1};
        }
        lVar.field_fullpath = this.f66842x;
        int i19 = this.f66839u;
        lVar.field_fileType = i19;
        lVar.field_totalLen = this.f66843y;
        if (i19 == 2) {
            lVar.field_wxamTotalLen = iO;
        }
        lVar.field_aesKey = str5;
        lVar.field_fileId = str4;
        lVar.field_priority = 2;
        lVar.field_chattype = d3.E4(this.f66836r.V0()) ? 1 : 0;
        lVar.f214952i = this.B;
        lVar.field_filemd5 = str6;
        lVar.j(this.f66825d, map);
        if (!x8.K0(str3)) {
            String str8 = (String) mapC.get(".msg.img.$tpauthkey");
            lVar.field_fileType = 19;
            lVar.field_authKey = str8;
            lVar.f214975z = str3;
            lVar.field_fileId = "";
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f66825d, "cdnautostart %s %b", "image_" + this.f66836r.getMsgId(), Boolean.valueOf(c3.Ma().f265160u.contains("image_" + this.f66836r.getMsgId())));
        if (c3.Ma().f265160u.contains("image_" + this.f66836r.getMsgId())) {
            c3.Ma().f265160u.remove("image_" + this.f66836r.getMsgId());
            lVar.field_autostart = true;
        } else if (lVar.f214952i != 0) {
            lVar.field_autostart = true;
        } else {
            lVar.field_autostart = false;
        }
        WeakReference weakReference = new WeakReference(this.C);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Cdn.CdnFSCJavaHelper", "startCdnDownload taskInfo field_mediaId:" + lVar.field_mediaId, null);
        hu0.v vVarCa = c3.Ca();
        kotlinx.coroutines.flow.m2 m2VarS3 = vVarCa != null ? vVarCa.S3(lVar) : null;
        if (m2VarS3 != null) {
            LifecycleScope lifecycleScope = rg0.j1.b().f345549g.f345451e;
            if (lifecycleScope != null) {
                us4.i.d(lifecycleScope, null, new hu0.z(m2VarS3, weakReference, null), 1, null);
            }
        } else {
            lVar = null;
        }
        if (lVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f66825d, "add recv task", null);
            return true;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(111L, 196L, 1L, false);
        com.tencent.mm.sdk.platformtools.m2.e(this.f66825d, "addRecvTask failed :%s", this.f66837s);
        this.f66837s = "";
        return false;
    }

    public final boolean L(final e0 e0Var, int i16, int i17, int i18, byte[] bArr) {
        String str;
        String str2;
        e0Var.D(i16);
        e0Var.z(i17 + i18);
        this.f66832n = i18;
        if (bArr != null) {
            w6.a(this.f66842x, bArr);
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f66825d, "onGYNetEnd : offset = " + e0Var.f66878c + " totalLen = " + e0Var.f66879d, null);
        if (e0Var.k()) {
            String strA = com.tencent.mm.sdk.platformtools.y1.a(this.f66842x);
            boolean zF = com.tencent.mm.sdk.platformtools.y1.f(this.f66842x);
            z7 z7VarA = z7.a(this.f66842x);
            String str3 = z7VarA.f199965f;
            if (str3 != null) {
                String strK = e8.k(str3, false, false);
                if (!z7VarA.f199965f.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            if (com.tencent.mm.sdk.platformtools.y1.g(this.f66842x)) {
                com.tencent.mm.sdk.platformtools.m2.j(this.f66825d, "hevc download is hevc %s", Boolean.valueOf(zF));
                String str4 = w6.i(this.f66842x, false) + "_temp";
                int iCa = D ? w6.d(this.f66842x, str4, false) >= 0 ? 0 : 1 : ((nt1.z) ((qt1.u) bv4.n0.c(qt1.u.class))).Ca(this.f66842x, str4, 1);
                int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_c2c_download_delete_hevc, 1);
                com.tencent.mm.sdk.platformtools.m2.j(this.f66825d, "convert jpg: %s path %s, config %s", Integer.valueOf(iCa), str4, Integer.valueOf(iSa));
                if (iCa != 0) {
                    zF = false;
                } else {
                    strA = com.tencent.mm.sdk.platformtools.y1.a(str4);
                    if (iSa == 1) {
                        w6.x(str4, this.f66842x);
                    } else {
                        String strFa = ((nt1.z) ((qt1.u) bv4.n0.c(qt1.u.class))).fa(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ca(this.f66836r, v55.t.f378974a.d(e0Var.l()), this.f66841w, null, strA, true, true));
                        w6.x(this.f66842x, strFa);
                        w6.x(str4, this.f66842x);
                        e0Var.s(strFa);
                    }
                }
                if (!zF) {
                    this.f66840v = false;
                    w6.h(this.f66842x);
                    u93 u93Var = (u93) this.f66828g.f66620a.f66594a;
                    K(e0Var, u93Var.f411425e.f406577d, u93Var.f411431n);
                    return false;
                }
            }
            if (zF) {
                if (this.f66841w.endsWith(strA)) {
                    str2 = this.f66841w;
                    strA = "";
                } else {
                    str2 = this.f66841w + strA;
                }
                String strCa = this.f66833o == 1 ? ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ca(this.f66836r, v55.w.f378982g, this.f66841w, null, strA, true, true) : ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ca(this.f66836r, v55.w.f378983h, this.f66841w, null, strA, true, true);
                com.tencent.mm.sdk.platformtools.m2.j(this.f66825d, "sceneEndproc ext:%s tmp:%s tmpfull:%s full:%s ", strA, this.f66841w, this.f66842x, strCa);
                if (!strCa.equals(this.f66842x)) {
                    w6.h(strCa);
                    w6.x(this.f66842x, strCa);
                }
                e0Var.m(str2);
                e0Var.A(f0.a(strCa));
                e0Var.o(this.f66833o);
                str = strCa;
            } else {
                if (this.f66833o == 1) {
                    e0 e0VarI2 = c2.ya().i2(Long.valueOf(this.f66830i));
                    e0VarI2.r(0L);
                    c2.ya().a7(Long.valueOf(this.f66830i), e0VarI2);
                }
                z2 z2VarO = a3.f199467a.o(z7VarA, null);
                if (z2VarO.a()) {
                    z2VarO.f199952a.e(z2VarO.f199953b);
                }
                str = null;
            }
        } else {
            str = null;
        }
        if (c2.ya().a7(Long.valueOf(this.f66831m), e0Var) < 0) {
            com.tencent.mm.sdk.platformtools.m2.e(this.f66825d, "onGYNetEnd : update img fail", null);
            this.f66827f.onSceneEnd(3, -1, "", this);
            return false;
        }
        if (this.f66826e != null) {
            ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.modelimage.c1$$a
                @Override // java.lang.Runnable
                public final void run() {
                    c1 c1Var = this.f66845d;
                    com.tencent.mm.modelbase.v0 v0Var = c1Var.f66826e;
                    e0 e0Var2 = e0Var;
                    v0Var.S(e0Var2.f66878c, e0Var2.f66879d, c1Var);
                }
            });
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f66825d, "cdntra check iscompleted :%b clientid:%s", Boolean.valueOf(e0Var.k()), this.f66837s);
        if (!e0Var.k()) {
            return true;
        }
        on4.a aVarPa = ((t30.b) ((qr.s0) bv4.n0.c(qr.s0.class))).Pa(this.f66836r);
        if (c2.ya().G0(this.f66836r, str, e0Var.f66882g, R.drawable.bzt, 1, aVarPa.u(), aVarPa.r(), -1, true)) {
            e0Var.f66896u = 1;
            e0Var.L = true;
            i8 i8VarS1 = sn0.g0.S1(this.f66836r.V0(), this.f66836r.getMsgId());
            if (i8VarS1 != null) {
                ((t30.b) ((qr.s0) bv4.n0.c(qr.s0.class))).Ta(i8VarS1, 1);
                ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().vb(i8VarS1.getMsgId(), i8VarS1, true);
                ((o30.w) ((qr.y0) bv4.n0.c(qr.y0.class))).Ka(i8VarS1, "NetSceneGetMsgImg");
            }
        }
        c2.ya().a7(Long.valueOf(this.f66831m), e0Var);
        com.tencent.mm.sdk.platformtools.m2.j(this.f66825d, "cdntra ext:%s %s %s  MediaCheckDuplicationStorage md5:%s", this.f66842x, str, e0Var.f66880e, this.A);
        com.tencent.mm.modelstat.t tVar = this.f66834p;
        if (tVar != null) {
            tVar.b(false, e0Var.f66879d);
        }
        p53.t0 t0Var = (p53.t0) bv4.n0.c(p53.t0.class);
        i8 i8Var = this.f66836r;
        v55.t tVar2 = v55.t.f378974a;
        String strBa = ((y40.b) t0Var).Ba(i8Var, this.f66833o == 1 ? v55.w.f378982g : v55.w.f378983h, e0Var.f66880e, "", "");
        if (!x8.K0(strBa)) {
            lx.b bVarIa = ((at1.a) ((mx.e) bv4.n0.c(mx.e.class))).Ia(strBa, this.f66836r.getType(), null, null);
            com.tencent.mm.sdk.platformtools.m2.j(this.f66825d, "imageCheckDup %s ret:%s hitCache:%s copyResult:%s replaceResult:%s", strBa, Integer.valueOf(bVarIa.f301238a), Boolean.valueOf(bVarIa.f301239b), Boolean.valueOf(bVarIa.f301240c), Long.valueOf(bVarIa.f301241d));
            if (!e0Var.j()) {
                long j16 = i16;
                if (j16 != w6.l(strBa) && !x8.K0(this.A)) {
                    lx.b bVarKa = ((at1.a) ((mx.e) bv4.n0.c(mx.e.class))).Ka(strBa, this.f66836r.getType(), this.A, j16, null);
                    com.tencent.mm.sdk.platformtools.m2.j(this.f66825d, "imageCheckDup hevc %s ret:%s hitCache:%s copyResult:%s replaceResult:%s", strBa, Integer.valueOf(bVarKa.f301238a), Boolean.valueOf(bVarKa.f301239b), Boolean.valueOf(bVarKa.f301240c), Long.valueOf(bVarKa.f301241d));
                }
            }
        }
        this.f66827f.onSceneEnd(0, 0, "", this);
        return false;
    }

    @Override // com.tencent.mm.modelbase.n1
    public void cancel() {
        LifecycleScope lifecycleScope;
        if (!x8.K0(this.f66837s) && c3.Ma() != null) {
            String mediaId = this.f66837s;
            WeakReference weakReference = new WeakReference(this.C);
            kotlin.jvm.internal.o.g(mediaId, "mediaId");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Cdn.CdnFSCJavaHelper", "cancelDownloadTask taskInfo field_mediaId:".concat(mediaId), null);
            hu0.v vVarCa = c3.Ca();
            kotlinx.coroutines.flow.m2 m2VarJ3 = vVarCa != null ? vVarCa.J3(mediaId) : null;
            if (m2VarJ3 != null && (lifecycleScope = rg0.j1.b().f345549g.f345451e) != null) {
                us4.i.d(lifecycleScope, null, new hu0.x(m2VarJ3, weakReference, null), 1, null);
            }
        }
        super.cancel();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f66827f = u0Var;
        com.tencent.mm.modelbase.o oVar = this.f66828g;
        u93 u93Var = (u93) oVar.f66620a.f66594a;
        o0 o0VarYa = c2.ya();
        long j16 = this.f66831m;
        e0 e0VarI2 = o0VarYa.i2(Long.valueOf(j16));
        long j17 = e0VarI2.f66876a;
        String str = this.f66825d;
        if (j17 == 0) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(111L, 195L, 1L, false);
            com.tencent.mm.sdk.platformtools.m2.e(str, "doScene id:%d  img:%s", Long.valueOf(j16), e0VarI2);
            return -1;
        }
        if (e0VarI2.f66892q != 0) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(111L, 194L, 1L, false);
            com.tencent.mm.sdk.platformtools.m2.e(str, "doSceneError, id:%d, status:%d", Long.valueOf(e0VarI2.f66876a), Integer.valueOf(e0VarI2.f66892q));
            return -1;
        }
        i8 i8Var = this.f66836r;
        if (p53.r1.a(i8Var)) {
            com.tencent.mm.sdk.platformtools.m2.e(str, "doSceneError, isUnreadMediaExpired id:%d, msgId:%s, msgSvrId:%s", Long.valueOf(e0VarI2.f66876a), Long.valueOf(i8Var.getMsgId()), Long.valueOf(i8Var.P0()));
            return -1;
        }
        String str2 = e0VarI2.f66880e;
        int i16 = this.f66833o;
        if (str2 == null || !str2.startsWith("SERVERID://")) {
            this.f66841w = e0VarI2.f66880e;
            this.f66842x = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(this.f66836r, v55.t.f378974a.d(e0VarI2.l()), this.f66841w, null, "");
        } else {
            if (i16 == 1) {
                this.f66841w = rj.k.g((e0VarI2.f66880e + "_hd").getBytes());
            } else {
                this.f66841w = rj.k.g(e0VarI2.f66880e.getBytes());
            }
            xv.y yVar = (xv.y) bv4.n0.c(xv.y.class);
            String str3 = this.f66841w;
            ((wv.j) yVar).getClass();
            hu0.c1 c1VarFa = c3.Fa();
            this.f66842x = c1VarFa != null ? c1VarFa.K3(str3) : null;
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "doscene id:%d comp:%d off:%d total:%d name:%s tmp:%s full:%s", Long.valueOf(e0VarI2.f66876a), Integer.valueOf(i16), Integer.valueOf(e0VarI2.f66878c), Integer.valueOf(e0VarI2.f66879d), str2, this.f66841w, this.f66842x);
        if (this.f66838t == 0) {
            this.f66838t = System.currentTimeMillis();
            this.f66839u = i16 != 1 ? 2 : 1;
        }
        if (K(e0VarI2, u93Var.f411425e.f406577d, u93Var.f411431n)) {
            return 0;
        }
        e0VarI2.n("");
        c2.ya().a7(Long.valueOf(j16), e0VarI2);
        u93Var.f411428h = e0VarI2.f66878c;
        u93Var.f411429i = this.f66832n;
        u93Var.f411427g = e0VarI2.f66879d;
        com.tencent.mm.modelstat.t tVar = this.f66834p;
        if (tVar != null) {
            tVar.a();
        }
        return dispatch(sVar, oVar, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 109;
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0096  */
    @Override // com.tencent.mm.network.l0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onGYNetEnd(int r17, int r18, int r19, java.lang.String r20, com.tencent.mm.network.v0 r21, byte[] r22) {
        /*
            Method dump skipped, instructions count: 220
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.modelimage.c1.onGYNetEnd(int, int, int, java.lang.String, com.tencent.mm.network.v0, byte[]):void");
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return this.f66833o == 0 ? 100 : 1280;
    }

    @Override // com.tencent.mm.modelbase.n1
    public com.tencent.mm.modelbase.p1 securityVerificationChecked(com.tencent.mm.network.v0 v0Var) {
        return com.tencent.mm.modelbase.p1.EOk;
    }

    public c1(long j16, long j17, String str, int i16, com.tencent.mm.modelbase.v0 v0Var, int i17) {
        this.f66825d = "MicroMsg.NetSceneGetMsgImg";
        this.f66830i = -1L;
        this.f66834p = null;
        this.f66836r = null;
        this.f66837s = "";
        this.f66838t = 0L;
        this.f66839u = 0;
        this.f66840v = true;
        this.f66841w = "";
        this.f66842x = "";
        this.f66843y = 0;
        this.f66844z = false;
        this.A = null;
        this.B = 0;
        this.C = new e1(this);
        nh5.a.g(null, j16 >= 0 && j17 >= 0 && v0Var != null);
        this.f66826e = v0Var;
        this.f66833o = i16;
        this.f66829h = j16;
        this.f66830i = j16;
        this.f66831m = j16;
        this.f66835q = j17;
        e0 e0VarI2 = c2.ya().i2(Long.valueOf(j16));
        if (i16 == 1) {
            long j18 = e0VarI2.f66894s;
            this.f66831m = j18;
            e0VarI2 = c2.ya().i2(Long.valueOf(j18));
        }
        this.f66825d = "MicroMsg.NetSceneGetMsgImg[" + this.f66831m + "]";
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new u93();
        lVar.f66575b = new v93();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getmsgimg";
        lVar.f66577d = 109;
        lVar.f66578e = 10;
        lVar.f66579f = 1000000010;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f66828g = oVarA;
        u93 u93Var = (u93) oVarA.f66620a.f66594a;
        i8 i8VarCh = sn0.g0.ch(str, j17);
        this.f66836r = i8VarCh;
        u93Var.f411428h = e0VarI2.f66878c;
        u93Var.f411427g = e0VarI2.f66879d;
        u93Var.f411431n = i8VarCh.P0();
        oh5 oh5Var = new oh5();
        oh5Var.f406577d = i8VarCh.V0();
        oh5Var.f406578e = true;
        u93Var.f411425e = oh5Var;
        oh5 oh5Var2 = new oh5();
        oh5Var2.f406577d = (String) rg0.j1.u().d().l(2, null);
        oh5Var2.f406578e = true;
        u93Var.f411426f = oh5Var2;
        u93Var.f411430m = i16;
        int i18 = e0VarI2.f66878c;
        if (i18 == 0) {
            this.f66834p = new com.tencent.mm.modelstat.t(109, false, e0VarI2.f66879d);
        }
        this.f66832n = 8192;
        if (v0Var != null) {
            x3.h(new d1(this, v0Var, i18, e0VarI2.f66879d));
        }
    }
}
