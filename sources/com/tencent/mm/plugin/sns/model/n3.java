package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import java.util.LinkedList;
import java.util.Vector;
import wq4.gy5;
import wq4.hy5;

/* loaded from: classes4.dex */
public class n3 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0, cw3.z {
    public static final Vector E = new Vector();
    public final int A;
    public final int B;
    public int C;
    public final int D;

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f154735d;

    /* renamed from: e, reason: collision with root package name */
    public final String f154736e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f154737f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f154738g;

    /* renamed from: h, reason: collision with root package name */
    public final long f154739h;

    /* renamed from: i, reason: collision with root package name */
    public long f154740i;

    /* renamed from: m, reason: collision with root package name */
    public long f154741m;

    /* renamed from: n, reason: collision with root package name */
    public int f154742n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f154743o;

    /* renamed from: p, reason: collision with root package name */
    public final String f154744p;

    /* renamed from: q, reason: collision with root package name */
    public String f154745q;

    /* renamed from: r, reason: collision with root package name */
    public long f154746r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f154747s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f154748t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f154749u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f154750v;

    /* renamed from: w, reason: collision with root package name */
    public final int f154751w;

    /* renamed from: x, reason: collision with root package name */
    public int f154752x;

    /* renamed from: y, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f154753y;

    /* renamed from: z, reason: collision with root package name */
    public long f154754z;

    public n3(String str, long j16, boolean z16, int i16, int i17, int i18, int i19, int i26) {
        this(str, j16, z16, i16, i17, i18, i19, i26, 1);
    }

    public static synchronized boolean K(String str) {
        SnsMethodCalculate.markStartTimeMs("addSnsUserReq", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
        Vector vector = E;
        if (vector.contains(str)) {
            SnsMethodCalculate.markEndTimeMs("addSnsUserReq", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
            return false;
        }
        vector.add(str);
        SnsMethodCalculate.markEndTimeMs("addSnsUserReq", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
        return true;
    }

    public static synchronized boolean O(String str) {
        SnsMethodCalculate.markStartTimeMs("removeUserReq", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
        E.remove(str);
        SnsMethodCalculate.markEndTimeMs("removeUserReq", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
        return true;
    }

    @Override // cw3.z
    public int A() {
        SnsMethodCalculate.markStartTimeMs("getFetchMode", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
        SnsMethodCalculate.markEndTimeMs("getFetchMode", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
        return this.A;
    }

    @Override // cw3.z
    public int E() {
        SnsMethodCalculate.markStartTimeMs("getPullType", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
        SnsMethodCalculate.markEndTimeMs("getPullType", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
        return -1;
    }

    @Override // cw3.z
    public boolean F() {
        SnsMethodCalculate.markStartTimeMs("isFp", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
        SnsMethodCalculate.markEndTimeMs("isFp", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
        return this.f154737f;
    }

    @Override // cw3.z
    public long G() {
        SnsMethodCalculate.markStartTimeMs("getUserLastId", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
        long j16 = this.f154741m;
        SnsMethodCalculate.markEndTimeMs("getUserLastId", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
        return j16;
    }

    @Override // cw3.z
    public boolean H() {
        SnsMethodCalculate.markStartTimeMs("isUpAll", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
        boolean z16 = this.f154748t;
        SnsMethodCalculate.markEndTimeMs("isUpAll", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
        return z16;
    }

    public final void L(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("checkLocalData", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
        int iF3 = l4.ic().F3(11, this.f154736e, this.f154738g);
        if (iF3 <= 10 && iF3 > 0 && i16 == 0 && i17 == 0) {
            this.f154749u = true;
        } else if (iF3 == 0) {
            this.f154747s = true;
        }
        SnsMethodCalculate.markEndTimeMs("checkLocalData", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
    }

    public final void M(hy5 hy5Var, String str) {
        SnsMethodCalculate.markStartTimeMs("insertListAndUpdateFaultInfo", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
        LinkedList linkedList = hy5Var.f401155f;
        String str2 = this.f154736e;
        s5.h(str2, this.f154751w, linkedList, str);
        long j16 = this.f154740i;
        LinkedList linkedList2 = hy5Var.f401155f;
        if (j16 == 0) {
            this.f154740i = ((SnsObject) linkedList2.getFirst()).Id;
        } else {
            this.f154740i = f1.a(j16);
        }
        this.f154741m = ((SnsObject) linkedList2.getLast()).Id;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsUserPage", "insertListAndUpdateFaultInfo userName %s maxId %s minId %s NewRequestTime %s", str2, pw3.x0.t0(this.f154740i), pw3.x0.t0(this.f154741m), Integer.valueOf(hy5Var.f401158i));
        f1.d(this.f154736e, this.f154740i, this.f154741m, hy5Var.f401158i);
        SnsMethodCalculate.markEndTimeMs("insertListAndUpdateFaultInfo", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
    }

    public final boolean N() {
        SnsMethodCalculate.markStartTimeMs("isAlbumSelf", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
        boolean z16 = this.f154751w == 64;
        SnsMethodCalculate.markEndTimeMs("isAlbumSelf", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
        return z16;
    }

    @Override // cw3.z
    public boolean b() {
        SnsMethodCalculate.markStartTimeMs("isUpFetchFinish", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
        SnsMethodCalculate.markEndTimeMs("isUpFetchFinish", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
        return false;
    }

    @Override // com.tencent.mm.modelbase.n1
    public final int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        SnsMethodCalculate.markStartTimeMs("doScene", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
        this.f154753y = u0Var;
        int iDispatch = dispatch(sVar, this.f154735d, this);
        SnsMethodCalculate.markEndTimeMs("doScene", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
        return iDispatch;
    }

    @Override // cw3.z
    public boolean e() {
        SnsMethodCalculate.markStartTimeMs("isOtherFetch", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
        boolean z16 = true;
        int i16 = this.A;
        if (i16 != 0 && i16 != 2 && i16 != 1) {
            z16 = false;
        }
        SnsMethodCalculate.markEndTimeMs("isOtherFetch", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
        return z16;
    }

    @Override // cw3.z
    public long g() {
        SnsMethodCalculate.markStartTimeMs("getRecentLimitID", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
        long j16 = this.f154754z;
        SnsMethodCalculate.markEndTimeMs("getRecentLimitID", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
        return j16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
        SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
        return 212;
    }

    @Override // cw3.z
    public String getUserName() {
        SnsMethodCalculate.markStartTimeMs("getUserName", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
        SnsMethodCalculate.markEndTimeMs("getUserName", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
        return this.f154736e;
    }

    @Override // cw3.z
    public boolean i() {
        SnsMethodCalculate.markStartTimeMs("isDownAll", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
        boolean z16 = this.f154747s;
        SnsMethodCalculate.markEndTimeMs("isDownAll", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
        return z16;
    }

    @Override // cw3.z
    public boolean j() {
        SnsMethodCalculate.markStartTimeMs("isNeedGetNextPage", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
        boolean z16 = this.f154749u;
        SnsMethodCalculate.markEndTimeMs("isNeedGetNextPage", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
        return z16;
    }

    @Override // cw3.z
    public int m() {
        SnsMethodCalculate.markStartTimeMs("respCount", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
        int i16 = this.C;
        SnsMethodCalculate.markEndTimeMs("respCount", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
        return i16;
    }

    @Override // cw3.z
    public String o() {
        SnsMethodCalculate.markStartTimeMs("getRecentTips", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
        String str = this.f154745q;
        SnsMethodCalculate.markEndTimeMs("getRecentTips", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x0616  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0804  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0835  */
    @Override // com.tencent.mm.network.l0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onGYNetEnd(int r29, int r30, int r31, java.lang.String r32, com.tencent.mm.network.v0 r33, byte[] r34) {
        /*
            Method dump skipped, instructions count: 2209
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.model.n3.onGYNetEnd(int, int, int, java.lang.String, com.tencent.mm.network.v0, byte[]):void");
    }

    @Override // cw3.z
    public boolean q() {
        SnsMethodCalculate.markStartTimeMs("isBgChange", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
        boolean z16 = this.f154743o;
        SnsMethodCalculate.markEndTimeMs("isBgChange", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
        return z16;
    }

    @Override // cw3.z
    public boolean s() {
        SnsMethodCalculate.markStartTimeMs("isPrivacy", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
        boolean z16 = this.f154750v;
        SnsMethodCalculate.markEndTimeMs("isPrivacy", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
        return z16;
    }

    @Override // cw3.z
    public long t() {
        SnsMethodCalculate.markStartTimeMs("getMaxLimitID", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
        long j16 = this.f154740i;
        SnsMethodCalculate.markEndTimeMs("getMaxLimitID", "com.tencent.mm.plugin.sns.model.NetSceneSnsUserPage");
        return j16;
    }

    public n3(String str, long j16, boolean z16, int i16, int i17, int i18, int i19, int i26, int i27) {
        this.f154739h = 0L;
        this.f154741m = 0L;
        this.f154742n = 0;
        this.f154743o = false;
        this.f154744p = "";
        this.f154745q = "";
        this.f154746r = 0L;
        this.f154747s = false;
        this.f154748t = false;
        this.f154749u = false;
        this.f154750v = false;
        this.f154752x = 0;
        this.A = -1;
        this.B = 0;
        this.C = 0;
        this.D = 0;
        this.D = i27;
        this.f154736e = str;
        this.f154740i = j16;
        this.f154738g = z16;
        this.A = i17;
        if (j16 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsUserPage", "fp userName " + str, null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsUserPage", "np userName " + str, null);
        }
        this.f154751w = i19;
        this.B = i26;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new gy5();
        lVar.f66575b = new hy5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/mmsnsuserpage";
        lVar.f66577d = 212;
        lVar.f66578e = 99;
        lVar.f66579f = 1000000099;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsUserPage", "filterType:%d sourceType:%d serverType:%d", Integer.valueOf(i18), Integer.valueOf(i19), Integer.valueOf(i26));
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f154735d = oVarA;
        gy5 gy5Var = (gy5) oVarA.f66620a.f66594a;
        gy5Var.f400388e = str;
        gy5Var.f400389f = j16;
        gy5Var.f400393m = i18;
        if (!com.tencent.mm.sdk.platformtools.r4.G().getBoolean("ShowWithTaEntrance_" + str, false)) {
            gy5Var.f400397q = 1;
        }
        boolean z17 = j16 == 0;
        this.f154737f = z17;
        if (i17 == 1 || i17 == 2 || i17 == 0) {
            gy5Var.f400391h = 0L;
            gy5Var.f400390g = i16;
            if (i17 == 1) {
                gy5Var.f400394n = 1;
            }
            this.f154751w = 16;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsUserPage", "maxId:%s, minId:%s, snsSource:%s, pullType:%s", pw3.x0.t0(j16), pw3.x0.t0(this.f154741m), Integer.valueOf(i16), Integer.valueOf(gy5Var.f400394n));
        } else {
            int iJ = l4.Jc().j(str);
            long jP3 = l4.ic().P3(z17 ? 0L : j16, iJ, str, z16);
            this.f154741m = jP3;
            gy5Var.f400391h = jP3;
            int iC = f1.c(jP3, j16, str);
            gy5Var.f400392i = iC;
            gy5Var.f400390g = i16;
            if (z17) {
                if (N()) {
                    com.tencent.mm.plugin.sns.storage.z1 z1VarHc = l4.hc();
                    z1VarHc.getClass();
                    SnsMethodCalculate.markStartTimeMs("getAlbumMd5", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
                    String str2 = z1VarHc.R0(str).field_albumMd5;
                    SnsMethodCalculate.markEndTimeMs("getAlbumMd5", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
                    this.f154744p = str2;
                } else {
                    com.tencent.mm.plugin.sns.storage.z1 z1VarHc2 = l4.hc();
                    z1VarHc2.getClass();
                    SnsMethodCalculate.markStartTimeMs("getMd5", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
                    String str3 = z1VarHc2.R0(str).field_md5;
                    SnsMethodCalculate.markEndTimeMs("getMd5", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
                    this.f154744p = str3;
                }
                if (this.f154744p == null) {
                    this.f154744p = "";
                }
                gy5Var.f400387d = this.f154744p;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsUserPage", "nextCount: " + iJ + " maxId:" + pw3.x0.t0(j16) + " minId:" + pw3.x0.t0(this.f154741m) + " lastReqTime:" + iC + " snsSource:" + i16 + " FirstPageMd5:" + this.f154744p, null);
        }
        this.f154739h = j16;
    }
}
