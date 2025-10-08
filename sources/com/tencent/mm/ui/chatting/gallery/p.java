package com.tencent.mm.ui.chatting.gallery;

import wq4.e74;

/* loaded from: classes7.dex */
public final class p implements t64.p {

    /* renamed from: a, reason: collision with root package name */
    public final com.tencent.mm.storage.i8 f189230a;

    /* renamed from: b, reason: collision with root package name */
    public aw0.t2 f189231b;

    /* renamed from: c, reason: collision with root package name */
    public final c74.c f189232c;

    /* renamed from: d, reason: collision with root package name */
    public final di5.l f189233d;

    /* renamed from: e, reason: collision with root package name */
    public final dm.n f189234e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f189235f;

    /* renamed from: g, reason: collision with root package name */
    public final int f189236g;

    /* renamed from: h, reason: collision with root package name */
    public final int f189237h;

    /* renamed from: i, reason: collision with root package name */
    public final int f189238i;

    /* renamed from: j, reason: collision with root package name */
    public int f189239j;

    /* JADX WARN: Removed duplicated region for block: B:57:0x02e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public p(com.tencent.mm.storage.i8 r27, aw0.t2 r28, c74.c r29, di5.l r30) {
        /*
            Method dump skipped, instructions count: 784
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.gallery.p.<init>(com.tencent.mm.storage.i8, aw0.t2, c74.c, di5.l):void");
    }

    @Override // t64.p
    public void a() {
        hb0.v0 v0Var = (hb0.v0) bv4.n0.c(hb0.v0.class);
        String strE = e();
        ((gb0.i1) v0Var).getClass();
        aw0.t2 t2VarG = aw0.b3.g(strE);
        if (t2VarG != null) {
            this.f189231b = t2VarG;
        }
    }

    @Override // t64.p
    public Long c() {
        return Long.valueOf(this.f189230a.getMsgId());
    }

    @Override // t64.p
    public int d() {
        return this.f189239j;
    }

    @Override // t64.p
    public String e() {
        dm.n nVar = this.f189234e;
        if (nVar != null) {
            return nVar.f214977v1;
        }
        return null;
    }

    @Override // t64.p
    public void f(int i16) {
        dm.n nVar = this.f189234e;
        if (nVar == null) {
            return;
        }
        nVar.f214980y1 = i16;
    }

    @Override // t64.p
    public boolean g() {
        return false;
    }

    @Override // t64.p
    public long getLength() {
        return this.f189234e != null ? r0.f214979x1 : this.f189231b.f9976m;
    }

    @Override // t64.p
    public boolean h() {
        return this.f189235f;
    }

    @Override // t64.p
    public String i() {
        dm.n nVar = this.f189234e;
        if (nVar != null) {
            return nVar.field_mediaId;
        }
        return null;
    }

    @Override // t64.p
    public boolean isFinished() {
        return this.f189231b.i() || this.f189231b.f9972i == 123;
    }

    @Override // t64.p
    public String j() {
        e74 e74Var;
        aw0.t2 t2Var = this.f189231b;
        int i16 = t2Var.f9987x;
        com.tencent.mm.storage.i8 i8Var = this.f189230a;
        if (i16 == -1) {
            if (com.tencent.mm.vfs.w6.k(t2Var.f())) {
                return this.f189231b.f();
            }
            bv4.m mVarC = bv4.n0.c(p53.t0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            return p53.t0.G5((p53.t0) mVarC, i8Var, v55.w.f378991s, i8Var.I0(), false, 8, null);
        }
        bv4.m mVarC2 = bv4.n0.c(p53.t0.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        String strG5 = p53.t0.G5((p53.t0) mVarC2, i8Var, v55.w.f378991s, i8Var.I0(), false, 8, null);
        if (i8Var.J0() == 1 && (e74Var = this.f189231b.H) != null && e74Var.f397992e) {
            try {
                String strS = com.tencent.mm.vfs.w6.s(strG5);
                if (strS == null) {
                    strS = "";
                }
                if (!wk5.i0.l(strS, "/", false)) {
                    strS = strS.concat("/");
                }
                String str = strS + com.tencent.mm.vfs.w6.r(strG5) + "_hd.mp4";
                boolean zK = com.tencent.mm.vfs.w6.k(str);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.C2CVideoDownloadTask", "local capture video, hdFilePath: " + str + ", exist: " + zK, null);
                if (zK) {
                    return str;
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.C2CVideoDownloadTask", "try to get hd filePath error: " + e16.getMessage(), null);
            }
        }
        return strG5;
    }

    @Override // t64.p
    public String k() {
        return null;
    }

    @Override // t64.p
    public void l() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.C2CVideoDownloadTask", "finishRemaining()", null);
        dm.n nVar = this.f189234e;
        aw0.b3.K(nVar != null ? nVar.f214977v1 : null, 2);
    }

    @Override // t64.p
    public boolean start() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.C2CVideoDownloadTask", "start task: path=" + j(), null);
        boolean zAa = ((gb0.c1) ((dp4.o) bv4.n0.c(dp4.o.class))).aa();
        com.tencent.mm.storage.i8 i8Var = this.f189230a;
        if (zAa) {
            if (i8Var.J0() == 1 && !i8Var.P2() && !i8Var.C2() && com.tencent.mm.sdk.platformtools.x8.K0(this.f189231b.L)) {
                return false;
            }
        } else if (i8Var.J0() == 1 && !i8Var.P2() && !i8Var.C2()) {
            return false;
        }
        dm.n nVar = this.f189234e;
        if (nVar == null) {
            return false;
        }
        if (nVar != null) {
            this.f189233d.invoke(nVar);
        }
        String strI = i();
        if (strI == null || strI.length() == 0) {
            return false;
        }
        long j16 = this.f189231b.f9969f;
        if (j16 < 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.C2CVideoDownloadTask", "video size[" + j16 + "] less than config size[0], do not stream video", null);
            hb0.v0 v0Var = (hb0.v0) bv4.n0.c(hb0.v0.class);
            aw0.t2 t2Var = this.f189231b;
            ((gb0.i1) v0Var).getClass();
            aw0.b3.F(t2Var, 9);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 17L, 1L, false);
            return false;
        }
        this.f189235f = true;
        ((o90.e) ((p90.j) bv4.n0.c(p90.j.class))).getClass();
        com.tencent.mm.modelsimple.h1.P(i8Var);
        boolean zO = aw0.m2.Ca().o();
        ((gb0.e1) ((hb0.n0) bv4.n0.c(hb0.n0.class))).getClass();
        aw0.m2.ga().d(nVar, zO);
        hb0.v0 v0Var2 = (hb0.v0) bv4.n0.c(hb0.v0.class);
        aw0.t2 t2Var2 = this.f189231b;
        ((gb0.i1) v0Var2).getClass();
        aw0.b3.F(t2Var2, 1);
        return true;
    }

    @Override // t64.p
    public void stop() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.C2CVideoDownloadTask", "stop()", null);
        this.f189235f = false;
        ((gb0.e1) ((hb0.n0) bv4.n0.c(hb0.n0.class))).getClass();
        hu0.w2 w2VarGa = aw0.m2.ga();
        String strI = i();
        c74.b bVarA = this.f189232c.a();
        w2VarGa.f(strI, new Integer[]{Integer.valueOf(bVarA.f20213a), Integer.valueOf(bVarA.f20214b), Integer.valueOf(bVarA.f20215c), Integer.valueOf(bVarA.f20216d), Integer.valueOf(bVarA.f20217e), Integer.valueOf(bVarA.f20218f), Integer.valueOf(bVarA.f20219g)});
    }
}
