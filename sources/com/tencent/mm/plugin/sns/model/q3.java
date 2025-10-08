package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import java.util.LinkedList;
import java.util.Vector;
import wq4.xy5;
import wq4.yy5;
import wq4.zy5;

/* loaded from: classes4.dex */
public class q3 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0, cw3.z {
    public static final Vector D = new Vector();
    public final int A;
    public int B;
    public final int C;

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f154833d;

    /* renamed from: e, reason: collision with root package name */
    public final String f154834e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f154835f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f154836g;

    /* renamed from: h, reason: collision with root package name */
    public final long f154837h;

    /* renamed from: i, reason: collision with root package name */
    public long f154838i;

    /* renamed from: m, reason: collision with root package name */
    public long f154839m;

    /* renamed from: n, reason: collision with root package name */
    public int f154840n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f154841o;

    /* renamed from: p, reason: collision with root package name */
    public final String f154842p;

    /* renamed from: q, reason: collision with root package name */
    public String f154843q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f154844r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f154845s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f154846t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f154847u;

    /* renamed from: v, reason: collision with root package name */
    public final int f154848v;

    /* renamed from: w, reason: collision with root package name */
    public int f154849w;

    /* renamed from: x, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f154850x;

    /* renamed from: y, reason: collision with root package name */
    public long f154851y;

    /* renamed from: z, reason: collision with root package name */
    public final int f154852z;

    public q3(String str, long j16, boolean z16, int i16, int i17, int i18, int i19, int i26) {
        this(str, j16, z16, i16, i17, i18, i19, i26, 1);
    }

    public static synchronized boolean K(String str) {
        SnsMethodCalculate.markStartTimeMs("addSnsWwUserReq", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        Vector vector = D;
        if (vector.contains(str)) {
            SnsMethodCalculate.markEndTimeMs("addSnsWwUserReq", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
            return false;
        }
        vector.add(str);
        SnsMethodCalculate.markEndTimeMs("addSnsWwUserReq", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        return true;
    }

    public static synchronized boolean P(String str) {
        SnsMethodCalculate.markStartTimeMs("removeWwUserReq", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        D.remove(str);
        SnsMethodCalculate.markEndTimeMs("removeWwUserReq", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        return true;
    }

    @Override // cw3.z
    public int A() {
        SnsMethodCalculate.markStartTimeMs("getFetchMode", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        SnsMethodCalculate.markEndTimeMs("getFetchMode", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        return this.f154852z;
    }

    @Override // cw3.z
    public int E() {
        SnsMethodCalculate.markStartTimeMs("getPullType", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        SnsMethodCalculate.markEndTimeMs("getPullType", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        return -1;
    }

    @Override // cw3.z
    public boolean F() {
        SnsMethodCalculate.markStartTimeMs("isFp", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        SnsMethodCalculate.markEndTimeMs("isFp", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        return this.f154835f;
    }

    @Override // cw3.z
    public long G() {
        SnsMethodCalculate.markStartTimeMs("getUserLastId", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        long j16 = this.f154839m;
        SnsMethodCalculate.markEndTimeMs("getUserLastId", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        return j16;
    }

    @Override // cw3.z
    public boolean H() {
        SnsMethodCalculate.markStartTimeMs("isUpAll", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        boolean z16 = this.f154845s;
        SnsMethodCalculate.markEndTimeMs("isUpAll", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        return z16;
    }

    public final void L(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("checkLocalData", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        int iF3 = l4.ic().F3(11, this.f154834e, this.f154836g);
        if (iF3 <= 10 && iF3 > 0 && i16 == 0 && i17 == 0) {
            this.f154846t = true;
        } else if (iF3 == 0 || (iF3 <= 10 && i17 == 207)) {
            this.f154844r = true;
        }
        SnsMethodCalculate.markEndTimeMs("checkLocalData", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
    }

    public final void M(yy5 yy5Var) {
        SnsMethodCalculate.markStartTimeMs("doFetchByContinueID", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        l4.xd().post(new p3(this, yy5Var));
        SnsMethodCalculate.markEndTimeMs("doFetchByContinueID", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
    }

    public final void N(zy5 zy5Var, String str) {
        SnsMethodCalculate.markStartTimeMs("insertListAndUpdateFaultInfo", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        LinkedList linkedList = zy5Var.f416469f;
        String str2 = this.f154834e;
        s5.h(str2, this.f154848v, linkedList, str);
        long j16 = this.f154838i;
        LinkedList linkedList2 = zy5Var.f416469f;
        if (j16 == 0) {
            this.f154838i = ((SnsObject) linkedList2.getFirst()).Id;
        } else {
            this.f154838i = f1.a(j16);
        }
        this.f154839m = ((SnsObject) linkedList2.getLast()).Id;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsWwUserPage", "insertListAndUpdateFaultInfo userName %s maxId %s minId %s NewRequestTime %s", str2, Long.valueOf(this.f154838i), Long.valueOf(this.f154839m), Integer.valueOf(zy5Var.f416472i));
        f1.d(this.f154834e, this.f154838i, this.f154839m, zy5Var.f416472i);
        SnsMethodCalculate.markEndTimeMs("insertListAndUpdateFaultInfo", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
    }

    public final boolean O() {
        SnsMethodCalculate.markStartTimeMs("isAlbumSelf", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        boolean z16 = this.f154848v == 64;
        SnsMethodCalculate.markEndTimeMs("isAlbumSelf", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        return z16;
    }

    @Override // cw3.z
    public boolean b() {
        SnsMethodCalculate.markStartTimeMs("isUpFetchFinish", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        SnsMethodCalculate.markEndTimeMs("isUpFetchFinish", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        return false;
    }

    @Override // com.tencent.mm.modelbase.n1
    public final int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        SnsMethodCalculate.markStartTimeMs("doScene", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        this.f154850x = u0Var;
        int iDispatch = dispatch(sVar, this.f154833d, this);
        SnsMethodCalculate.markEndTimeMs("doScene", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        return iDispatch;
    }

    @Override // cw3.z
    public boolean e() {
        SnsMethodCalculate.markStartTimeMs("isOtherFetch", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        boolean z16 = true;
        int i16 = this.f154852z;
        if (i16 != 0 && i16 != 2 && i16 != 1) {
            z16 = false;
        }
        SnsMethodCalculate.markEndTimeMs("isOtherFetch", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        return z16;
    }

    @Override // cw3.z
    public long g() {
        SnsMethodCalculate.markStartTimeMs("getRecentLimitID", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        long j16 = this.f154851y;
        SnsMethodCalculate.markEndTimeMs("getRecentLimitID", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        return j16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        return 5203;
    }

    @Override // cw3.z
    public String getUserName() {
        SnsMethodCalculate.markStartTimeMs("getUserName", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        SnsMethodCalculate.markEndTimeMs("getUserName", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        return this.f154834e;
    }

    @Override // cw3.z
    public boolean i() {
        SnsMethodCalculate.markStartTimeMs("isDownAll", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        boolean z16 = this.f154844r;
        SnsMethodCalculate.markEndTimeMs("isDownAll", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        return z16;
    }

    @Override // cw3.z
    public boolean j() {
        SnsMethodCalculate.markStartTimeMs("isNeedGetNextPage", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        boolean z16 = this.f154846t;
        SnsMethodCalculate.markEndTimeMs("isNeedGetNextPage", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        return z16;
    }

    @Override // cw3.z
    public int m() {
        SnsMethodCalculate.markStartTimeMs("respCount", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        int i16 = this.B;
        SnsMethodCalculate.markEndTimeMs("respCount", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        return i16;
    }

    @Override // cw3.z
    public String o() {
        SnsMethodCalculate.markStartTimeMs("getRecentTips", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        String str = this.f154843q;
        SnsMethodCalculate.markEndTimeMs("getRecentTips", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        return str;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        String str2;
        String str3;
        String str4;
        String str5;
        zy5 zy5Var;
        com.tencent.mm.modelbase.m mVar;
        int i19;
        String str6;
        String str7;
        SnsMethodCalculate.markStartTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsWwUserPage", "netId : " + i16 + " errType :" + i17 + " errCode: " + i18 + " errMsg :" + str, null);
        zy5 zy5Var2 = (zy5) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        int i26 = this.C;
        String str8 = this.f154834e;
        com.tencent.mm.modelbase.o oVar = this.f154833d;
        int i27 = this.f154852z;
        if (i27 == -1) {
            SnsMethodCalculate.markStartTimeMs("handleNormalRequest", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
            int retCode = oVar.f66621b.getRetCode();
            str2 = "onGYNetEnd";
            com.tencent.mm.modelbase.n nVar = oVar.f66621b;
            if (retCode == 207 || nVar.getRetCode() == 0 || com.tencent.mm.storage.x2.a(nVar.getRetCode())) {
                if (nVar.getRetCode() == 2003) {
                    str4 = str8;
                    l4.ic().d1(str4);
                } else {
                    str4 = str8;
                }
                this.f154843q = zy5Var2.f416477q;
                this.f154849w = zy5Var2.f416473m;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsWwUserPage", "ForSameMd5 count: " + zy5Var2.f416473m + " , objCount:" + zy5Var2.f416468e + ", retTips:" + this.f154843q + ", ContinueID:" + zy5Var2.f416476p + ", requestTime:" + i26, null);
                this.f154851y = zy5Var2.f416475o;
                String strS0 = pw3.x0.s0(this.f154838i);
                LinkedList linkedList = zy5Var2.f416469f;
                this.B = linkedList.size();
                com.tencent.mm.modelbase.m mVar2 = oVar.f66620a;
                boolean z16 = this.f154835f;
                boolean z17 = this.f154836g;
                if (z16) {
                    str5 = "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage";
                    l4.hc().D2(str4, zy5Var2.f416479s);
                    String str9 = zy5Var2.f416467d;
                    String str10 = this.f154842p;
                    if (str10.equals(str9)) {
                        long jP3 = l4.ic().P3(z16 ? 0L : this.f154837h, this.f154849w, this.f154834e, this.f154836g);
                        this.f154839m = jP3;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsWwUserPage", "md5 is nochange the new minid %s", Long.valueOf(jP3));
                        L(i17, i18);
                        P(str4);
                        com.tencent.mm.plugin.sns.storage.y1 y1VarR0 = l4.hc().R0(str4);
                        this.f154850x.onSceneEnd(y1VarR0.field_lastFirstPageRequestErrType, y1VarR0.field_lastFirstPageRequestErrCode, str, this);
                        SnsMethodCalculate.markEndTimeMs("handleNormalRequest", str5);
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsWwUserPage", "fp  " + linkedList.size(), null);
                        SnsMethodCalculate.markStartTimeMs("readfpInfo", str5);
                        if (!z16 || str10.equals(zy5Var2.f416467d)) {
                            zy5Var = zy5Var2;
                            mVar = mVar2;
                            i19 = i26;
                            SnsMethodCalculate.markEndTimeMs("readfpInfo", str5);
                        } else {
                            this.f154840n = zy5Var2.f416470g;
                            com.tencent.mm.plugin.sns.storage.y1 y1VarR02 = l4.hc().R0(str4);
                            y1VarR02.field_icount = this.f154840n;
                            xy5 xy5Var = zy5Var2.f416481u;
                            if (xy5Var != null) {
                                String str11 = xy5Var.f414744m;
                                String strGa = l4.ga();
                                StringBuilder sb6 = new StringBuilder();
                                sb6.append(str4);
                                mVar = mVar2;
                                sb6.append("bg_");
                                String string = sb6.toString();
                                StringBuilder sb7 = new StringBuilder();
                                sb7.append(str4);
                                i19 = i26;
                                sb7.append("tbg_");
                                String string2 = sb7.toString();
                                if (y1VarR02.field_bgUrl == null || (str6 = y1VarR02.field_bgId) == null || !str6.equals(str11)) {
                                    y1VarR02.field_older_bgId = y1VarR02.field_bgId;
                                    StringBuilder sb8 = new StringBuilder();
                                    zy5Var = zy5Var2;
                                    sb8.append(f6.d(strGa, str4));
                                    sb8.append(string);
                                    if (com.tencent.mm.vfs.w6.k(sb8.toString())) {
                                        com.tencent.mm.vfs.w6.h(f6.d(strGa, str4) + string2);
                                        com.tencent.mm.vfs.w6.Q(f6.d(strGa, str4), string, string2);
                                    }
                                    this.f154841o = true;
                                    y1VarR02.F0();
                                } else {
                                    zy5Var = zy5Var2;
                                }
                                y1VarR02.field_bgId = str11;
                                y1VarR02.field_bgUrl = xy5Var.f414739e;
                                y1VarR02.field_snsBgId = 0L;
                                y1VarR02.field_imBGaeskey = xy5Var.f414742h;
                                y1VarR02.field_imBGauthkey = xy5Var.f414743i;
                                y1VarR02.field_imBGmd5sum = xy5Var.f414741g;
                                y1VarR02.field_imBGfileid = xy5Var.f414745n;
                                com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) l4.Ta()).n(str4, true);
                                if (d3VarN != null) {
                                    if ((((wx0.j) ((n60.k) ((o60.b0) bv4.n0.c(o60.b0.class))).aa()).G0(str4) & 2) == 0) {
                                        d3VarN.h3("");
                                    } else {
                                        d3VarN.h3(xy5Var.f414738d);
                                    }
                                }
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsWwUserPage", "readfpInfo, id:%s, url:%s", y1VarR02.field_bgId, y1VarR02.field_bgUrl);
                            } else {
                                zy5Var = zy5Var2;
                                mVar = mVar2;
                                i19 = i26;
                            }
                            l4.hc().J1(y1VarR02);
                            SnsMethodCalculate.markEndTimeMs("readfpInfo", str5);
                        }
                        if (nVar.getRetCode() == 207 || nVar.getRetCode() == 2001 || nVar.getRetCode() == 2004 || nVar.getRetCode() == 2005) {
                            com.tencent.mm.modelbase.m mVar3 = mVar;
                            int i28 = i19;
                            zy5 zy5Var3 = zy5Var;
                            l4.hc().M1(str4, "");
                            if (!linkedList.isEmpty()) {
                                if (O()) {
                                    l4.hc().m1(str4, zy5Var3.f416467d, i17, i18);
                                } else {
                                    l4.hc().v1(str4, zy5Var3.f416467d, i17, i18);
                                }
                                l4.ic().d6(str4, z17, pw3.x0.s0(((SnsObject) linkedList.getFirst()).Id));
                                l4.ic().q6(str4, z17, pw3.x0.s0(((SnsObject) linkedList.getLast()).Id));
                                N(zy5Var3, strS0);
                            } else if (zy5Var3.f416476p == 0 || nVar.getRetCode() == 207 || i28 > 50) {
                                l4.ic().e6(str4, z17);
                                this.f154839m = this.f154838i;
                            } else {
                                yy5 yy5Var = (yy5) mVar3.f66594a;
                                yy5Var.f415647f = zy5Var3.f416476p;
                                M(yy5Var);
                            }
                            L(i17, i18);
                            P(str4);
                            this.f154850x.onSceneEnd(i17, i18, str, this);
                            SnsMethodCalculate.markEndTimeMs("handleNormalRequest", str5);
                        } else if (linkedList.size() == 0) {
                            zy5 zy5Var4 = zy5Var;
                            if (zy5Var4.f416476p == 0 || nVar.getRetCode() == 207 || i19 > 50) {
                                this.f154850x.onSceneEnd(i17, i18, str, this);
                            } else {
                                yy5 yy5Var2 = (yy5) mVar.f66594a;
                                yy5Var2.f415647f = zy5Var4.f416476p;
                                M(yy5Var2);
                            }
                            SnsMethodCalculate.markEndTimeMs("handleNormalRequest", str5);
                        } else {
                            zy5 zy5Var5 = zy5Var;
                            if (O()) {
                                l4.hc().m1(str4, zy5Var5.f416467d, i17, i18);
                            } else {
                                l4.hc().v1(str4, zy5Var5.f416467d, i17, i18);
                            }
                            N(zy5Var5, strS0);
                            P(str4);
                            this.f154850x.onSceneEnd(i17, i18, str, this);
                            SnsMethodCalculate.markEndTimeMs("handleNormalRequest", str5);
                        }
                    }
                } else {
                    linkedList.size();
                    if (linkedList.isEmpty()) {
                        str7 = "handleNormalRequest";
                        if (zy5Var2.f416476p == 0 || nVar.getRetCode() == 207 || i26 > 50) {
                            this.f154847u = nVar.getRetCode() == 203;
                            l4.ic().q6(str4, z17, strS0);
                            this.f154844r = true;
                            this.f154839m = this.f154838i;
                        } else {
                            yy5 yy5Var3 = (yy5) mVar2.f66594a;
                            yy5Var3.f415647f = zy5Var2.f416476p;
                            M(yy5Var3);
                        }
                    } else {
                        str7 = "handleNormalRequest";
                        N(zy5Var2, strS0);
                    }
                    P(str4);
                    this.f154850x.onSceneEnd(i17, i18, str, this);
                    str5 = "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage";
                    SnsMethodCalculate.markEndTimeMs(str7, str5);
                }
            } else {
                P(str8);
                this.f154850x.onSceneEnd(i17, i18, str, this);
                SnsMethodCalculate.markEndTimeMs("handleNormalRequest", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
                str5 = "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage";
            }
            str3 = str5;
        } else {
            str2 = "onGYNetEnd";
            str3 = "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage";
            SnsMethodCalculate.markStartTimeMs("handleAdvanceRequest", str3);
            int retCode2 = oVar.f66621b.getRetCode();
            com.tencent.mm.modelbase.n nVar2 = oVar.f66621b;
            if (retCode2 == 207 || nVar2.getRetCode() == 0 || com.tencent.mm.storage.x2.a(nVar2.getRetCode())) {
                this.f154843q = zy5Var2.f416477q;
                this.f154849w = zy5Var2.f416473m;
                StringBuilder sb9 = new StringBuilder("ForSameMd5: ");
                sb9.append(zy5Var2.f416473m);
                sb9.append(" , objCount:  ");
                sb9.append(zy5Var2.f416468e);
                sb9.append(", retTips:");
                sb9.append(this.f154843q);
                sb9.append(", prePageDayEndFlag:");
                sb9.append(zy5Var2.f416480t);
                sb9.append(", ObjectList:");
                LinkedList linkedList2 = zy5Var2.f416469f;
                sb9.append(linkedList2.size());
                sb9.append(", ContinueID:");
                sb9.append(zy5Var2.f416476p);
                sb9.append(", requestTime:");
                sb9.append(i26);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsWwUserPage", sb9.toString(), null);
                this.f154851y = zy5Var2.f416475o;
                if (linkedList2.size() == 0) {
                    if (zy5Var2.f416476p == 0 || nVar2.getRetCode() == 207 || i26 > 50) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneSnsWwUserPage", "error: server give size zero", null);
                        this.f154847u = nVar2.getRetCode() == 203;
                        if (i27 == 1) {
                            this.f154845s = true;
                        } else {
                            this.f154844r = true;
                        }
                        P(str8);
                        this.f154850x.onSceneEnd(i17, i18, str, this);
                        this.f154839m = this.f154838i;
                    } else {
                        yy5 yy5Var4 = (yy5) oVar.f66620a.f66594a;
                        yy5Var4.f415647f = zy5Var2.f416476p;
                        M(yy5Var4);
                    }
                    SnsMethodCalculate.markEndTimeMs("handleAdvanceRequest", str3);
                } else {
                    if (i27 == 1) {
                        if (zy5Var2.f416480t) {
                            long j16 = ((SnsObject) linkedList2.getFirst()).Id;
                        }
                    } else if (i27 == 0) {
                        long j17 = ((SnsObject) linkedList2.getFirst()).Id;
                    }
                    String strS02 = pw3.x0.s0(((SnsObject) linkedList2.getFirst()).Id);
                    SnsMethodCalculate.markStartTimeMs("insertSearchCacheList", str3);
                    s5.h(str8, this.f154848v, linkedList2, strS02);
                    s5.u(linkedList2, i27);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsWwUserPage", "insertSearchCacheList userName:%s maxId:%s minId:%s NewRequestTime:%s", str8, Long.valueOf(s5.f154913a), Long.valueOf(s5.f154914b), Integer.valueOf(zy5Var2.f416472i));
                    SnsMethodCalculate.markEndTimeMs("insertSearchCacheList", str3);
                    P(str8);
                    this.f154850x.onSceneEnd(i17, i18, str, this);
                    SnsMethodCalculate.markEndTimeMs("handleAdvanceRequest", str3);
                }
            } else {
                P(str8);
                this.f154850x.onSceneEnd(i17, i18, str, this);
                SnsMethodCalculate.markEndTimeMs("handleAdvanceRequest", str3);
            }
        }
        SnsMethodCalculate.markEndTimeMs(str2, str3);
    }

    @Override // cw3.z
    public boolean q() {
        SnsMethodCalculate.markStartTimeMs("isBgChange", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        boolean z16 = this.f154841o;
        SnsMethodCalculate.markEndTimeMs("isBgChange", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        return z16;
    }

    @Override // cw3.z
    public boolean s() {
        SnsMethodCalculate.markStartTimeMs("isPrivacy", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        boolean z16 = this.f154847u;
        SnsMethodCalculate.markEndTimeMs("isPrivacy", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        return z16;
    }

    @Override // cw3.z
    public long t() {
        SnsMethodCalculate.markStartTimeMs("getMaxLimitID", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        long j16 = this.f154838i;
        SnsMethodCalculate.markEndTimeMs("getMaxLimitID", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwUserPage");
        return j16;
    }

    public q3(String str, long j16, boolean z16, int i16, int i17, int i18, int i19, int i26, int i27) {
        this.f154837h = 0L;
        this.f154839m = 0L;
        this.f154840n = 0;
        this.f154841o = false;
        this.f154842p = "";
        this.f154843q = "";
        this.f154844r = false;
        this.f154845s = false;
        this.f154846t = false;
        this.f154847u = false;
        this.f154849w = 0;
        this.f154852z = -1;
        this.A = 0;
        this.B = 0;
        this.C = 0;
        this.C = i27;
        this.f154834e = str;
        this.f154838i = j16;
        this.f154836g = z16;
        this.f154852z = i17;
        if (j16 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsWwUserPage", "fp userName " + str, null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsWwUserPage", "np userName " + str, null);
        }
        this.f154848v = i19;
        this.A = i26;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new yy5();
        lVar.f66575b = new zy5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/mmsnswwuserpage";
        lVar.f66577d = 5203;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f154833d = oVarA;
        yy5 yy5Var = (yy5) oVarA.f66620a.f66594a;
        yy5Var.f415646e = str;
        yy5Var.f415647f = j16;
        yy5Var.f415651m = i18;
        boolean z17 = j16 == 0;
        this.f154835f = z17;
        if (i17 == 1 || i17 == 2 || i17 == 0) {
            yy5Var.f415649h = 0L;
            yy5Var.f415648g = i16;
            if (i17 == 1) {
                yy5Var.f415652n = 1;
            }
            this.f154848v = 16;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsWwUserPage", "maxId:%s, minId:%s, snsSource:%s, pullType:%s", pw3.x0.t0(j16), pw3.x0.t0(this.f154839m), Integer.valueOf(i16), Integer.valueOf(yy5Var.f415652n));
        } else {
            int iJ = l4.Jc().j(str);
            boolean z18 = z17;
            long jP3 = l4.ic().P3(z17 ? 0L : j16, iJ, str, z16);
            this.f154839m = jP3;
            yy5Var.f415649h = jP3;
            int iC = f1.c(jP3, j16, str);
            yy5Var.f415650i = iC;
            yy5Var.f415648g = i16;
            if (z18) {
                if (O()) {
                    com.tencent.mm.plugin.sns.storage.z1 z1VarHc = l4.hc();
                    z1VarHc.getClass();
                    SnsMethodCalculate.markStartTimeMs("getAlbumMd5", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
                    String str2 = z1VarHc.R0(str).field_albumMd5;
                    SnsMethodCalculate.markEndTimeMs("getAlbumMd5", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
                    this.f154842p = str2;
                } else {
                    com.tencent.mm.plugin.sns.storage.z1 z1VarHc2 = l4.hc();
                    z1VarHc2.getClass();
                    SnsMethodCalculate.markStartTimeMs("getMd5", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
                    String str3 = z1VarHc2.R0(str).field_md5;
                    SnsMethodCalculate.markEndTimeMs("getMd5", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
                    this.f154842p = str3;
                }
                if (this.f154842p == null) {
                    this.f154842p = "";
                }
                yy5Var.f415645d = this.f154842p;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsWwUserPage", "nextCount: " + iJ + " maxId:" + pw3.x0.t0(j16) + " minId:" + pw3.x0.t0(this.f154839m) + " lastReqTime:" + iC + " snsSource:" + i16 + " FirstPageMd5:" + this.f154842p, null);
        }
        this.f154837h = j16;
    }
}
