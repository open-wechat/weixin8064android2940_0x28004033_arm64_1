package com.tencent.mm.ui.chatting.gallery;

import wq4.e74;

/* loaded from: classes7.dex */
public final class g implements t64.p {

    /* renamed from: a */
    public final com.tencent.mm.storage.i8 f188917a;

    /* renamed from: b */
    public final aw0.t2 f188918b;

    /* renamed from: c */
    public final c74.c f188919c;

    /* renamed from: d */
    public final aw0.h3 f188920d;

    /* renamed from: e */
    public dm.n f188921e;

    /* renamed from: f */
    public aw0.t2 f188922f;

    /* renamed from: g */
    public final int f188923g;

    /* renamed from: h */
    public final int f188924h;

    /* renamed from: i */
    public final int f188925i;

    /* renamed from: j */
    public boolean f188926j;

    /* renamed from: k */
    public int f188927k;

    public g(com.tencent.mm.storage.i8 msg, aw0.t2 videoInfo, c74.c reporter, aw0.h3 parseInfo) {
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(videoInfo, "videoInfo");
        kotlin.jvm.internal.o.g(reporter, "reporter");
        kotlin.jvm.internal.o.g(parseInfo, "parseInfo");
        this.f188917a = msg;
        this.f188918b = videoInfo;
        this.f188919c = reporter;
        this.f188920d = parseInfo;
        String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("AndroidOnlineVideoArgs");
        boolean z16 = false;
        if (!(strD == null || strD.length() == 0)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.C2COriginVideoDownloadTask", "online video config : " + strD, null);
            kotlin.jvm.internal.o.d(strD);
            String[] strArr = (String[]) new wk5.t(";").e(strD, 0).toArray(new String[0]);
            if (strArr.length >= 4) {
                this.f188923g = com.tencent.mm.sdk.platformtools.x8.O(strArr[0], 5);
                this.f188924h = com.tencent.mm.sdk.platformtools.x8.O(strArr[1], 1);
                this.f188927k = com.tencent.mm.sdk.platformtools.x8.O(strArr[2], 75);
                this.f188925i = com.tencent.mm.sdk.platformtools.x8.O(strArr[3], 1) * 1048576;
                z16 = true;
            }
        }
        if (!z16) {
            this.f188923g = 5;
            this.f188924h = 1;
            this.f188927k = 75;
            this.f188925i = 1048576;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.C2COriginVideoDownloadTask", "parseConfig preload[%d] downloadSec[%d], needFinish[%d], minStreamSize[%d]", Integer.valueOf(this.f188923g), Integer.valueOf(this.f188924h), Integer.valueOf(this.f188927k), Integer.valueOf(this.f188925i));
    }

    @Override // t64.p
    public void a() {
        hb0.v0 v0Var = (hb0.v0) bv4.n0.c(hb0.v0.class);
        String strE = e();
        ((gb0.i1) v0Var).getClass();
        aw0.t2 t2VarG = aw0.b3.g(strE);
        if (t2VarG != null) {
            this.f188922f = t2VarG;
        }
    }

    @Override // t64.p
    public Long c() {
        return Long.valueOf(this.f188917a.getMsgId());
    }

    @Override // t64.p
    public int d() {
        return this.f188927k;
    }

    @Override // t64.p
    public String e() {
        dm.n nVar = this.f188921e;
        if (nVar != null) {
            return nVar.f214977v1;
        }
        return null;
    }

    @Override // t64.p
    public void f(int i16) {
        dm.n nVar = this.f188921e;
        if (nVar == null) {
            return;
        }
        nVar.f214980y1 = i16;
    }

    @Override // t64.p
    public boolean g() {
        return true;
    }

    @Override // t64.p
    public long getLength() {
        return this.f188921e != null ? r0.f214979x1 : this.f188918b.f9976m;
    }

    @Override // t64.p
    public boolean h() {
        return this.f188926j;
    }

    @Override // t64.p
    public String i() {
        dm.n nVar = this.f188921e;
        if (nVar != null) {
            return nVar.field_mediaId;
        }
        return null;
    }

    @Override // t64.p
    public boolean isFinished() {
        aw0.t2 t2Var = this.f188922f;
        if (t2Var != null) {
            return t2Var.i() || t2Var.f9972i == 123;
        }
        return false;
    }

    @Override // t64.p
    public String j() {
        e74 e74Var;
        aw0.t2 t2Var = this.f188918b;
        if (com.tencent.mm.sdk.platformtools.x8.K0(t2Var.S)) {
            return null;
        }
        int i16 = t2Var.f9987x;
        com.tencent.mm.storage.i8 i8Var = this.f188917a;
        if (i16 == -1) {
            return !com.tencent.mm.vfs.w6.k(t2Var.f()) ? ((gb0.c) ((dp4.m) bv4.n0.c(dp4.m.class))).da(i8Var, true) : t2Var.f();
        }
        String strDa = ((gb0.c) ((dp4.m) bv4.n0.c(dp4.m.class))).da(i8Var, true);
        if (i8Var.J0() == 1 && (e74Var = t2Var.H) != null && e74Var.f397992e) {
            try {
                String strS = com.tencent.mm.vfs.w6.s(strDa);
                if (strS == null) {
                    strS = "";
                }
                if (!wk5.i0.l(strS, "/", false)) {
                    strS = strS.concat("/");
                }
                String str = strS + com.tencent.mm.vfs.w6.r(strDa) + "_hd.mp4";
                boolean zK = com.tencent.mm.vfs.w6.k(str);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.C2COriginVideoDownloadTask", "local capture video, hdFilePath: " + str + ", exist: " + zK, null);
                if (zK) {
                    return str;
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.C2COriginVideoDownloadTask", "try to get hd filePath error: " + e16.getMessage(), null);
            }
        }
        return strDa;
    }

    @Override // t64.p
    public String k() {
        return null;
    }

    @Override // t64.p
    public void l() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.C2COriginVideoDownloadTask", "finishRemaining()", null);
        dm.n nVar = this.f188921e;
        aw0.b3.K(nVar != null ? nVar.f214977v1 : null, 2);
    }

    public final aw0.t2 m(String str) {
        if (str == null) {
            return null;
        }
        aw0.t2 t2Var = this.f188918b;
        t2Var.o(str);
        aw0.t2 t2Var2 = new aw0.t2();
        t2Var2.f9980q = t2Var.h();
        t2Var2.f9982s = t2Var.e();
        t2Var2.f9973j = this.f188917a.getCreateTime();
        t2Var2.f9965c = t2Var.f9965c;
        t2Var2.f9977n = t2Var.f9977n;
        t2Var2.n(t2Var.f9981r);
        t2Var2.f9969f = this.f188920d.f9776g;
        t2Var2.f9976m = t2Var.f9976m;
        t2Var2.f9983t = 0;
        t2Var2.f9961a = str;
        t2Var2.f9974k = com.tencent.mm.sdk.platformtools.x8.i1();
        t2Var2.f9978o = 0;
        t2Var2.f9987x = 1;
        t2Var2.p(111);
        return t2Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0137  */
    @Override // t64.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean start() {
        /*
            Method dump skipped, instructions count: 568
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.gallery.g.start():boolean");
    }

    @Override // t64.p
    public void stop() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.C2COriginVideoDownloadTask", "stop()", null);
        this.f188926j = false;
        ((gb0.e1) ((hb0.n0) bv4.n0.c(hb0.n0.class))).getClass();
        hu0.w2 w2VarGa = aw0.m2.ga();
        String strI = i();
        c74.b bVarA = this.f188919c.a();
        w2VarGa.f(strI, new Integer[]{Integer.valueOf(bVarA.f20213a), Integer.valueOf(bVarA.f20214b), Integer.valueOf(bVarA.f20215c), Integer.valueOf(bVarA.f20216d), Integer.valueOf(bVarA.f20217e), Integer.valueOf(bVarA.f20218f), Integer.valueOf(bVarA.f20219g)});
    }
}
