package oh3;

import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.api.TPOptionalID;
import java.lang.ref.WeakReference;
import r53.i3;
import wq4.tb0;
import wq4.ub0;

/* loaded from: classes7.dex */
public class l0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {
    public static p0 C;
    public hu0.m0 A;
    public final hu0.m0 B;

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f319735d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f319736e;

    /* renamed from: f */
    public com.tencent.mm.modelbase.v0 f319737f;

    /* renamed from: g */
    public com.tencent.mm.pluginsdk.model.app.d f319738g;

    /* renamed from: h */
    public long f319739h;

    /* renamed from: i */
    public final String f319740i;

    /* renamed from: m */
    public final long f319741m;

    /* renamed from: n */
    public final String f319742n;

    /* renamed from: o */
    public i8 f319743o;

    /* renamed from: p */
    public String f319744p;

    /* renamed from: q */
    public long f319745q;

    /* renamed from: r */
    public String f319746r;

    /* renamed from: s */
    public final int f319747s;

    /* renamed from: t */
    public int f319748t;

    /* renamed from: u */
    public final boolean f319749u;

    /* renamed from: v */
    public final boolean f319750v;

    /* renamed from: w */
    public final int f319751w;

    /* renamed from: x */
    public final long f319752x;

    /* renamed from: y */
    public int f319753y;

    /* renamed from: z */
    public boolean f319754z;

    public l0(String str, com.tencent.mm.modelbase.v0 v0Var) {
        this(str, 0L, "", v0Var, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:171:0x00d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void K(oh3.l0 r31, hu0.j1 r32) {
        /*
            Method dump skipped, instructions count: 1270
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: oh3.l0.K(oh3.l0, hu0.j1):void");
    }

    public static boolean M(i8 i8Var, String str) {
        if (i8Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneDownloadAppAttach", "fileLanDownloadFinish msgInfo is null", null);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneDownloadAppAttach", "fileLanDownloadFinish msgId:%s, msgSvrId:%s", Long.valueOf(i8Var.getMsgId()), Long.valueOf(i8Var.P0()));
        com.tencent.mm.pluginsdk.model.app.d dVarR0 = ((com.tencent.mm.pluginsdk.model.app.e) ((cs.q0) ((ds.q0) bv4.n0.c(ds.q0.class))).aa()).R0(i8Var.getMsgId(), i8Var.V0());
        if (dVarR0 == null) {
            return false;
        }
        String strN = N(dVarR0.field_createTime, i8Var.V0(), i8Var.getMsgId());
        boolean zY = w6.y(str, dVarR0.field_fileFullPath, true);
        if (zY) {
            dVarR0.field_status = 199L;
            dVarR0.field_offset = dVarR0.field_totalLen;
            boolean zUpdate = ((com.tencent.mm.pluginsdk.model.app.e) ((cs.q0) ((ds.q0) bv4.n0.c(ds.q0.class))).aa()).update(dVarR0, new String[0]);
            Object[] objArr = new Object[3];
            if (strN == null) {
                strN = "";
            }
            objArr[0] = strN;
            objArr[1] = Boolean.valueOf(zUpdate);
            objArr[2] = Boolean.valueOf(zY);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneDownloadAppAttach", "fileLanDownloadFinish mediaId:%s, updateRsult:%s, move result:%s", objArr);
            ((at1.a) ((mx.e) bv4.n0.c(mx.e.class))).Ca(dVarR0.field_fileFullPath, 6, null, null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneDownloadAppAttach", "file move fail!!! %s => %s", str, dVarR0.field_fileFullPath);
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.idkeyStat(198L, 45L, dVarR0.field_totalLen, false);
        g0Var.idkeyStat(198L, 46L, 1L, false);
        g0Var.idkeyStat(198L, com.tencent.mm.storage.d3.E4(i8Var.V0()) ? 48L : 47L, 1L, false);
        i8 i8VarCh = sn0.g0.ch(dVarR0.field_msgInfoTalker, dVarR0.field_msgInfoId);
        int iFa = ((gs.e) ((hs.y) bv4.n0.c(hs.y.class))).Fa(i8VarCh, dVarR0);
        if (i8VarCh.S0() == 5 || iFa != 0) {
            i8VarCh.C1(3);
            ((gs.e) ((hs.y) bv4.n0.c(hs.y.class))).Ma(i8VarCh, dVarR0, 0, true);
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().vb(i8VarCh.getMsgId(), i8VarCh, true);
        } else {
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().e0(new s53.d0(i8VarCh.V0(), "update", i8VarCh, 0));
        }
        return true;
    }

    public static String N(long j16, String str, long j17) {
        return hu0.x1.b("downattach", j16, str, j17 + "");
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void L(final int r10, final int r11, final java.lang.String r12, final com.tencent.mm.modelbase.n1 r13) {
        /*
            Method dump skipped, instructions count: 313
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: oh3.l0.L(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }

    public String O() {
        com.tencent.mm.pluginsdk.model.app.d dVar = this.f319738g;
        return dVar == null ? "" : dVar.field_mediaSvrId;
    }

    public void P(final q0 q0Var) {
        boolean z16 = this.f319749u;
        if (!z16) {
            this.A = new hu0.m0() { // from class: oh3.l0$$c
                @Override // hu0.m0
                public final void a(hu0.j1 j1Var) {
                    l0 l0Var = this.f319761a;
                    l0Var.getClass();
                    if (j1Var.f264993a == hu0.i1.f264975q) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneDownloadAppAttach", "onTask cancel mediaId:%s", l0Var.f319744p);
                        ds.g0 g0VarAa = ((cs.q0) ((ds.q0) bv4.n0.c(ds.q0.class))).aa();
                        String str = l0Var.f319738g.field_msgInfoTalker;
                        long j16 = l0Var.f319741m;
                        com.tencent.mm.pluginsdk.model.app.d dVarR0 = ((com.tencent.mm.pluginsdk.model.app.e) g0VarAa).R0(j16, str);
                        l0Var.f319738g = dVarR0;
                        if (dVarR0 == null) {
                            Long lValueOf = Long.valueOf(j16);
                            String str2 = l0Var.f319740i;
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneDownloadAppAttach", "pause get by msgid  %s null then get by mediaId %s", lValueOf, str2);
                            l0Var.f319738g = ((com.tencent.mm.pluginsdk.model.app.e) ((cs.q0) ((ds.q0) bv4.n0.c(ds.q0.class))).aa()).O0(str2);
                        }
                        com.tencent.mm.pluginsdk.model.app.d dVar = l0Var.f319738g;
                        if (dVar == null) {
                            return;
                        }
                        dVar.field_status = 102L;
                        if (!l0Var.f319749u) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneDownloadAppAttach", "pause done %s", Boolean.valueOf(((com.tencent.mm.pluginsdk.model.app.e) ((cs.q0) ((ds.q0) bv4.n0.c(ds.q0.class))).aa()).update(l0Var.f319738g, new String[0])));
                        }
                        q0 q0Var2 = q0Var;
                        if (q0Var2 != null) {
                            q0Var2.d0(l0Var);
                        }
                        l0Var.A = null;
                    }
                }
            };
            ((wv.f) ((xv.x) bv4.n0.c(xv.x.class))).aa(this.f319744p, new WeakReference(this.A));
        }
        com.tencent.mm.pluginsdk.model.app.d dVar = this.f319738g;
        Boolean boolValueOf = Boolean.valueOf(z16);
        boolean z17 = x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneDownloadAppAttach", "summerbig pause listener[%s], info[%s], justSaveFile[%b], stack[%s]", q0Var, dVar, boolValueOf, new c4());
    }

    public final boolean Q() {
        ds.g0 g0VarAa = ((cs.q0) ((ds.q0) bv4.n0.c(ds.q0.class))).aa();
        try {
            com.tencent.mm.pluginsdk.model.app.d dVar = this.f319738g;
            rn0.q qVarU = rn0.q.u(sn0.g0.ch(dVar.field_msgInfoTalker, dVar.field_msgInfoId).j());
            String str = qVarU.f347423f;
            String str2 = qVarU.f347455n;
            String str3 = qVarU.f347475s;
            long j16 = qVarU.f347447l;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneDownloadAppAttach", "tryRescueFileFromPreviousDownload title: " + str + ", ext: " + str2 + ", size: " + j16, null);
            String strS = w6.s(this.f319738g.field_fileFullPath);
            if (!str.endsWith(str2)) {
                str = str + "." + str2;
            }
            for (int i16 = 0; i16 < 20; i16++) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(strS);
                sb6.append('/');
                sb6.append(i16 == 0 ? "" : i16 + "_");
                sb6.append(str);
                String string = sb6.toString();
                com.tencent.mm.vfs.x1 x1VarN = w6.n(string);
                if (x1VarN != null && x1VarN.f199919c == j16) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneDownloadAppAttach", "Found same size file: " + string, null);
                    if (str3.equalsIgnoreCase(w6.q(string))) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneDownloadAppAttach", "Found same MD5 file: " + string, null);
                        com.tencent.mm.pluginsdk.model.app.e eVar = (com.tencent.mm.pluginsdk.model.app.e) g0VarAa;
                        eVar.getClass();
                        com.tencent.mm.pluginsdk.model.app.d dVar2 = new com.tencent.mm.pluginsdk.model.app.d();
                        dVar2.field_fileFullPath = string;
                        if (!eVar.get(dVar2, "fileFullPath")) {
                            dVar2 = null;
                        }
                        if (dVar2 == null) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneDownloadAppAttach", "No occupied, possibly table miss.", null);
                            this.f319738g.field_fileFullPath = string;
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneDownloadAppAttach", "Occupied, copy " + string + " -> " + this.f319738g.field_fileFullPath, null);
                            w6.c(string, this.f319738g.field_fileFullPath);
                        }
                        com.tencent.mm.pluginsdk.model.app.d dVar3 = this.f319738g;
                        dVar3.field_totalLen = j16;
                        dVar3.field_offset = j16;
                        dVar3.field_status = 199L;
                        ((com.tencent.mm.pluginsdk.model.app.e) g0VarAa).update(dVar3, new String[0]);
                        return true;
                    }
                }
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneDownloadAppAttach", e16, "tryRescueFileFromPreviousDownload failed.", new Object[0]);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneDownloadAppAttach", "No same file found.", null);
        return false;
    }

    @Override // com.tencent.mm.modelbase.n1
    public void cancel() {
        super.cancel();
        com.tencent.mm.pluginsdk.model.app.d dVar = this.f319738g;
        if (dVar != null) {
            long j16 = dVar.field_status;
            ((com.tencent.mm.pluginsdk.model.app.a3) ((vr.x1) bv4.n0.c(vr.x1.class))).aa(false);
            if (j16 == 101) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneDownloadAppAttach", "cancel netscene, but status is downloading!", null);
                P(null);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:180:0x029b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0335 A[PHI: r3
  0x0335: PHI (r3v82 long) = (r3v81 long), (r3v89 long) binds: [B:203:0x0327, B:205:0x0330] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.tencent.mm.modelbase.n1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int doScene(com.tencent.mm.network.s r26, com.tencent.mm.modelbase.u0 r27) {
        /*
            Method dump skipped, instructions count: 1026
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: oh3.l0.doScene(com.tencent.mm.network.s, com.tencent.mm.modelbase.u0):int");
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return TPOptionalID.OPTION_ID_BEFORE_BOOL_VIDEO_ENABLE_MEDIA_CODEC_RELEASE_OUTPUT_BUFFER_WITH_TIMESTAMP;
    }

    /* JADX WARN: Removed duplicated region for block: B:217:0x029e  */
    @Override // com.tencent.mm.network.l0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onGYNetEnd(int r17, int r18, int r19, java.lang.String r20, com.tencent.mm.network.v0 r21, byte[] r22) {
        /*
            Method dump skipped, instructions count: 994
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: oh3.l0.onGYNetEnd(int, int, int, java.lang.String, com.tencent.mm.network.v0, byte[]):void");
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return 400;
    }

    @Override // com.tencent.mm.modelbase.n1
    public com.tencent.mm.modelbase.p1 securityVerificationChecked(com.tencent.mm.network.v0 v0Var) {
        return com.tencent.mm.modelbase.p1.EOk;
    }

    public l0(long j16, String str, String str2, com.tencent.mm.modelbase.v0 v0Var) {
        this(str2, j16, str, v0Var, 0);
        this.f319741m = j16;
    }

    public l0(long j16, String str, long j17, int i16, com.tencent.mm.modelbase.v0 v0Var, boolean z16) {
        this.f319738g = null;
        this.f319739h = -1L;
        this.f319740i = "";
        this.f319741m = 0L;
        this.f319742n = "";
        this.f319743o = null;
        this.f319744p = "";
        this.f319745q = 0L;
        this.f319746r = "";
        this.f319747s = 0;
        this.f319748t = 0;
        this.f319749u = false;
        this.f319750v = false;
        this.f319752x = 0L;
        this.f319753y = 0;
        this.f319754z = false;
        this.A = null;
        this.B = new hu0.m0() { // from class: oh3.l0$$b
            @Override // hu0.m0
            public final void a(hu0.j1 j1Var) {
                l0.K(this.f319760a, j1Var);
            }
        };
        this.f319752x = j17;
        this.f319741m = j16;
        this.f319742n = str;
        com.tencent.mm.pluginsdk.model.app.d dVarR0 = ((com.tencent.mm.pluginsdk.model.app.e) ((cs.q0) ((ds.q0) bv4.n0.c(ds.q0.class))).aa()).R0(j16, str);
        this.f319738g = dVarR0;
        this.f319737f = v0Var;
        this.f319750v = z16;
        this.f319751w = i16;
        if (dVarR0 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneDownloadAppAttach", "big appMsg, info is null, msgid = , svrId" + j16, Long.valueOf(j17));
            return;
        }
        Long lValueOf = Long.valueOf(dVarR0.field_msgInfoId);
        com.tencent.mm.pluginsdk.model.app.d dVar = this.f319738g;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneDownloadAppAttach", "summerbig NetSceneDownloadAppAttach1, msgId:%s, mediaId:%s, path:%s", lValueOf, dVar.field_mediaId, dVar.field_fileFullPath);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new tb0();
        lVar.f66575b = new ub0();
        lVar.f66576c = "/cgi-bin/micromsg-bin/downloadappattach";
        lVar.f66577d = TPOptionalID.OPTION_ID_BEFORE_BOOL_VIDEO_ENABLE_MEDIA_CODEC_RELEASE_OUTPUT_BUFFER_WITH_TIMESTAMP;
        lVar.f66578e = 106;
        lVar.f66579f = 1000000106;
        this.f319735d = lVar.a();
    }

    public l0(com.tencent.mm.pluginsdk.model.app.d dVar, boolean z16) {
        this.f319739h = -1L;
        this.f319740i = "";
        this.f319741m = 0L;
        this.f319742n = "";
        this.f319743o = null;
        this.f319744p = "";
        this.f319745q = 0L;
        this.f319746r = "";
        this.f319747s = 0;
        this.f319748t = 0;
        this.f319749u = false;
        this.f319750v = false;
        this.f319752x = 0L;
        this.f319753y = 0;
        this.f319754z = false;
        this.A = null;
        this.B = new hu0.m0() { // from class: oh3.l0$$b
            @Override // hu0.m0
            public final void a(hu0.j1 j1Var) {
                l0.K(this.f319760a, j1Var);
            }
        };
        this.f319738g = dVar;
        this.f319749u = z16;
        String str = dVar.field_mediaId;
        this.f319740i = str;
        this.f319737f = null;
        this.f319747s = 0;
        if (dVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneDownloadAppAttach", "summerbig <init>, info is null, mediaId = " + str, null);
            return;
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new tb0();
        lVar.f66575b = new ub0();
        lVar.f66576c = "/cgi-bin/micromsg-bin/downloadappattach";
        lVar.f66577d = TPOptionalID.OPTION_ID_BEFORE_BOOL_VIDEO_ENABLE_MEDIA_CODEC_RELEASE_OUTPUT_BUFFER_WITH_TIMESTAMP;
        lVar.f66578e = 106;
        lVar.f66579f = 1000000106;
        this.f319735d = lVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneDownloadAppAttach", "summerbig NetSceneDownloadAppAttach2 info msgId:%s, fullpath[%s], justSaveFile[%b], stack[%s]", Long.valueOf(dVar.field_msgInfoId), dVar.field_fileFullPath, Boolean.valueOf(z16), new c4());
    }

    public l0(String str, long j16, String str2, com.tencent.mm.modelbase.v0 v0Var, int i16) {
        this.f319738g = null;
        this.f319739h = -1L;
        this.f319740i = "";
        this.f319741m = 0L;
        this.f319742n = "";
        this.f319743o = null;
        this.f319744p = "";
        this.f319745q = 0L;
        this.f319746r = "";
        this.f319747s = 0;
        this.f319748t = 0;
        this.f319749u = false;
        this.f319750v = false;
        this.f319752x = 0L;
        this.f319753y = 0;
        this.f319754z = false;
        this.A = null;
        this.B = new hu0.m0() { // from class: oh3.l0$$b
            @Override // hu0.m0
            public final void a(hu0.j1 j1Var) {
                l0.K(this.f319760a, j1Var);
            }
        };
        this.f319740i = str;
        this.f319741m = j16;
        this.f319742n = str2;
        this.f319737f = v0Var;
        this.f319747s = i16;
        com.tencent.mm.pluginsdk.model.app.d dVarR0 = ((com.tencent.mm.pluginsdk.model.app.e) ((cs.q0) ((ds.q0) bv4.n0.c(ds.q0.class))).aa()).R0(j16, str2);
        this.f319738g = dVarR0;
        if (dVarR0 == null) {
            this.f319738g = ((com.tencent.mm.pluginsdk.model.app.e) ((cs.q0) ((ds.q0) bv4.n0.c(ds.q0.class))).aa()).O0(str);
        }
        if (this.f319738g == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneDownloadAppAttach", "summerbig <init>, info is null, mediaId = " + str, null);
            return;
        }
        Long lValueOf = Long.valueOf(j16);
        Long lValueOf2 = Long.valueOf(this.f319738g.field_msgInfoId);
        com.tencent.mm.pluginsdk.model.app.d dVar = this.f319738g;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneDownloadAppAttach", "summerbig NetSceneDownloadAppAttach3, oriMsgId:%s, msgId:%s, mediaId:%s, path:%s", lValueOf, lValueOf2, dVar.field_mediaId, dVar.field_fileFullPath);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new tb0();
        lVar.f66575b = new ub0();
        lVar.f66576c = "/cgi-bin/micromsg-bin/downloadappattach";
        lVar.f66577d = TPOptionalID.OPTION_ID_BEFORE_BOOL_VIDEO_ENABLE_MEDIA_CODEC_RELEASE_OUTPUT_BUFFER_WITH_TIMESTAMP;
        lVar.f66578e = 106;
        lVar.f66579f = 1000000106;
        this.f319735d = lVar.a();
        com.tencent.mm.pluginsdk.model.app.d dVar2 = this.f319738g;
        String str3 = dVar2.field_fileFullPath;
        long j17 = dVar2.field_type;
        String str4 = this.f319738g.field_signature;
    }
}
